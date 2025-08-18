package com.github.alexanderdombroski.awsrainforest.service;

import com.github.alexanderdombroski.awsrainforest.model.gallery.GalleryImage;
import com.github.alexanderdombroski.awsrainforest.repository.GalleryRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@Service
public class GalleryService {
    private final GalleryRepository galleryRepository;

    public GalleryService(GalleryRepository galleryRepository) {
        this.galleryRepository = galleryRepository;
    }

    public GalleryImage getGalleryImage(String galleryImageId) {
        return this.galleryRepository.getGalleryImage(galleryImageId);
    }

    public String getGalleryImageUrl(String galleryImageId, int expiresIn) {
        return this.galleryRepository.getGalleryImageUrl(galleryImageId, expiresIn);
    }

    public void AddGalleryImage(MultipartFile file) {
        var galleryImage = new GalleryImage();
        galleryImage.setId(UUID.randomUUID().toString());
        galleryImage.setContentType(file.getContentType());
        try {
            byte[] bytes = file.getBytes();
            galleryImage.setContent(bytes);
            galleryImage.setSize(bytes.length);
            this.galleryRepository.AddGalleryImage(galleryImage);
        } catch (Exception e) {
            throw new RuntimeException("Failed to add gallery image", e);
        }
    }

    public List<String> getAllGalleryImageUrls() {
        return this.galleryRepository.getAllGalleryImageUrls();
    }
}
