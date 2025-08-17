package com.github.alexanderdombroski.awsrainforest.repository;

import com.github.alexanderdombroski.awsrainforest.model.gallery.Gallery;
import com.github.alexanderdombroski.awsrainforest.model.gallery.GalleryImage;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.GetObjectPresignRequest;

import java.net.URL;
import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class GalleryRepository {

    private final S3Client s3Client;
    @SuppressWarnings({"unused", "FieldCanBeLocal"})
    private final DynamoDbClient dynamoDbClient;
    private final S3Presigner s3Presigner;

    @Value("${aws.s3.bucket}")
    private String bucketName;

    public GalleryRepository(S3Client s3Client, DynamoDbClient dynamoDbClient, S3Presigner s3Presigner) {
        this.s3Client = s3Client;
        this.dynamoDbClient = dynamoDbClient;
        this.s3Presigner = s3Presigner;
    }

//    public Gallery getGallery() {
//        this.s3Client.listObjects(ListObjectsRequest.builder().bucket(bucketName).build());
//
//    }

    public GalleryImage getGalleryImage(String galleryImageId) {
        GalleryImage img = new GalleryImage();
        GetObjectRequest req = GetObjectRequest.builder().bucket(bucketName).key(galleryImageId).build();
        try (ResponseInputStream<GetObjectResponse> s3Object = s3Client.getObject(req)) {
            var response = s3Object.response();
            img.setId(galleryImageId);
            img.setSize(response.contentLength());
            img.setContentType(response.contentType());
            img.setContent(s3Object.readAllBytes());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return img;
    }

    /**
     * Gets a pre-signed URL to access an image. Specify how many images the images url is good for
     */
    public String getGalleryImageUrl(String galleryImageId, int expiresIn) {
        GetObjectRequest req = GetObjectRequest.builder().bucket(bucketName).key(galleryImageId).build();
        GetObjectPresignRequest signedReq = GetObjectPresignRequest.builder().getObjectRequest(req).signatureDuration(Duration.ofMinutes(expiresIn)).build();
        URL presignedUrl = this.s3Presigner.presignGetObject(signedReq).url();
        return presignedUrl.toString();
    }

    public List<String> getAllGalleryImageUrls() {
        ListObjectsV2Request req = ListObjectsV2Request.builder().bucket(bucketName).build();

        return s3Client.listObjectsV2(req).contents().stream().map(S3Object::key).map(key -> {
            GetObjectRequest getObjectRequest = GetObjectRequest.builder()
                    .bucket(bucketName)
                    .key(key)
                    .build();

            GetObjectPresignRequest signedReq = GetObjectPresignRequest.builder()
                    .getObjectRequest(getObjectRequest)
                    .signatureDuration(Duration.ofMinutes(10))
                    .build();
            return this.s3Presigner.presignGetObject(signedReq).url().toString();
        }).toList();
    }

    public void AddGalleryImage(GalleryImage galleryImage) {
        PutObjectRequest req = PutObjectRequest.builder().bucket(bucketName).key(galleryImage.getId()).contentType(galleryImage.getContentType()).build();
        this.s3Client.putObject(req, RequestBody.fromBytes(galleryImage.getContent()));
    }
}
