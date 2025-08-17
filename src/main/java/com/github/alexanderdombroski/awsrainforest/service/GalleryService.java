package com.github.alexanderdombroski.awsrainforest.service;

import com.github.alexanderdombroski.awsrainforest.model.gallery.GalleryImage;
import com.github.alexanderdombroski.awsrainforest.repository.GalleryRepository;
import org.springframework.stereotype.Service;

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
}
