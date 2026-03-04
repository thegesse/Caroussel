package com.geese.caroussel.service;

import com.geese.caroussel.model.ImageItem;

import java.util.List;

public interface ImageProvider {
    List<ImageItem> getImages();
    int getTotalImages();
}
