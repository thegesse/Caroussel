package com.geese.caroussel.service;

import com.geese.caroussel.model.ImageItem;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class LocalImageProvider implements ImageProvider {
    private final List<ImageItem> images;

    public LocalImageProvider() {
        this.images = Arrays.asList(
                new ImageItem("/com/geese/caroussel/images/image1.jpg", "inside canyon"),
                new ImageItem("/com/geese/caroussel/images/image2.jpg", "big stone"),
                new ImageItem("/com/geese/caroussel/images/image3.jpg", "big rock"),
                new ImageItem("/com/geese/caroussel/images/image4.jpg", "snowy mountains"),
                new ImageItem("/com/geese/caroussel/images/image5.jpg", "desert canyon")
        );
    }

    @Override
    public List<ImageItem> getImages() {
        return Collections.unmodifiableList(images);
    }

    @Override
    public int getTotalImages() {
        return images.size();
    }
}
