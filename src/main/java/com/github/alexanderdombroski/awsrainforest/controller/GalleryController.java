package com.github.alexanderdombroski.awsrainforest.controller;

import com.github.alexanderdombroski.awsrainforest.model.gallery.Gallery;
import com.github.alexanderdombroski.awsrainforest.model.gallery.GalleryImage;
import com.github.alexanderdombroski.awsrainforest.service.GalleryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/gallery")
public class GalleryController {

    private final GalleryService galleryService;

    public GalleryController(GalleryService galleryService) {
        this.galleryService = galleryService;
    }

//    @GetMapping
//    public Gallery getGallery() {
//
//    }

    @GetMapping("/id")
    public GalleryImage getGalleryImage(@RequestParam String galleryImageId) {
        return galleryService.getGalleryImage(galleryImageId);
    }

    @GetMapping("/url/id")
    public String getGalleryImageUrl(@RequestParam String galleryImageId, @RequestParam int expiresIn) {
        return galleryService.getGalleryImageUrl(galleryImageId, expiresIn);
    }
}
