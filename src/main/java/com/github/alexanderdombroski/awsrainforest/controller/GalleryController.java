package com.github.alexanderdombroski.awsrainforest.controller;

import com.github.alexanderdombroski.awsrainforest.model.gallery.Gallery;
import com.github.alexanderdombroski.awsrainforest.model.gallery.GalleryImage;
import com.github.alexanderdombroski.awsrainforest.service.GalleryService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5173")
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

    @GetMapping("/url")
    public List<String> getAllGalleryImageUrls() {
        return this.galleryService.getAllGalleryImageUrls();
    }

    @GetMapping("/{id}")
    public GalleryImage getGalleryImage(@PathVariable("id") String galleryImageId) {
        return galleryService.getGalleryImage(galleryImageId);
    }

    @GetMapping("/url/{id}")
    public String getGalleryImageUrl(@PathVariable("id") String galleryImageId, @RequestParam int expiresIn) {
        return galleryService.getGalleryImageUrl(galleryImageId, expiresIn);
    }

    @PostMapping
    public void addGalleryImage(@RequestParam("image") MultipartFile file) {
        galleryService.AddGalleryImage(file);
    }
}
