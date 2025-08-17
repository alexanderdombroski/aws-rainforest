package com.github.alexanderdombroski.awsrainforest.model.gallery;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;

@Data
@AllArgsConstructor
public class Gallery {
    private String id;
    private ArrayList<GalleryImage> images;
}
