package com.geese.caroussel.model;

import java.util.Objects;

public class ImageItem {
    private final String imagePath;
    private final String caption;

    public ImageItem(String imagePath, String caption) {
        this.imagePath = Objects.requireNonNull(imagePath, "imagePath is null");
        this.caption = Objects.requireNonNull(caption, "caption is null");
    }

    public String getImagePath() {
        return imagePath;
    }
    public String getCaption() {
        return caption;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ImageItem imageItem = (ImageItem) o;
        return imagePath.equals(imageItem.imagePath);
    }

    @Override
    public int hashCode() {
        return Objects.hash(imagePath);
    }
}
