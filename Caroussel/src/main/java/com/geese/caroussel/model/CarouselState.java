package com.geese.caroussel.model;

public class CarouselState {
    private int currentIndex;
    private final int totalImages;
    private boolean isPlaying;

    public CarouselState(int totalImages) {
        this.totalImages = totalImages;
        this.isPlaying = false;
        this.currentIndex = 0;
    }

    public int getCurrentIndex() {
        return currentIndex;
    }
    public void setCurrentIndex(int index) {
        this.currentIndex = Math.floorMod(index, totalImages);
    }

    public void next() {
        currentIndex = (currentIndex + 1) % totalImages;
    }

    public void previous() {
        currentIndex = (currentIndex - 1 + totalImages) % totalImages;
    }

    public boolean isPlaying() {
        return isPlaying;
    }

    public void setPlaying(boolean playing) {
        isPlaying = playing;
    }

    public int getTotalImages() {
        return totalImages;
    }
}
