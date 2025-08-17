package com.github.alexanderdombroski.awsrainforest.model.gallery;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GalleryImage {
    private String id;
    private String filename;
    private String url;
    private long size;
    private String contentType;
    private byte[] content;
}
