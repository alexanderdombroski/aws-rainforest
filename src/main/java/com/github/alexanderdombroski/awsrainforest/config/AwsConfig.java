package com.github.alexanderdombroski.awsrainforest.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import software.amazon.awssdk.auth.credentials.ProfileCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;

@Configuration
public class AwsConfig {

    private final ProfileCredentialsProvider credentialsProvider = ProfileCredentialsProvider.builder().profileName("default").build();

    @Bean
    public S3Client s3client() {
        return S3Client.builder().region(Region.US_WEST_2).credentialsProvider(credentialsProvider).build();
    }

    @Bean
    public DynamoDbClient dynamoDbClient() {
        return DynamoDbClient.builder().region(Region.US_WEST_2).credentialsProvider(credentialsProvider).build();
    }

    @Bean
    public S3Presigner s3Presigner() {
        return S3Presigner.builder().region(Region.US_WEST_2).credentialsProvider(credentialsProvider).build();
    }
}
