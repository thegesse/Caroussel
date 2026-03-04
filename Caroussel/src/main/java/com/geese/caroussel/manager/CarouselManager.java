package com.geese.caroussel.manager;

import com.geese.caroussel.model.CarouselState;
import com.geese.caroussel.model.ImageItem;
import com.geese.caroussel.service.ImageProvider;
import com.geese.caroussel.service.nextNav;
import com.geese.caroussel.service.previousNav;
import com.geese.caroussel.service.randomNav;

public class CarouselManager {
    private final ImageProvider imageProvider;
    private final CarouselState state;
    private final nextNav nextNav;
    private final previousNav previousNav;
    private final randomNav randomNav;

    public CarouselManager(ImageProvider provider) {
        this.imageProvider = provider;
        this.state = new CarouselState(provider.getTotalImages());
        this.nextNav = new nextNav();
        this.previousNav = new previousNav();
        this.randomNav = new randomNav();
    }

    public ImageItem getCurrentImage() {
        return imageProvider.getImages().get(state.getCurrentIndex());
    }

    public ImageItem next() {
        state.setCurrentIndex(nextNav.nextIndex(state));
        return getCurrentImage();
    }

    public ImageItem previous() {
        state.setCurrentIndex(previousNav.nextIndex(state));
        return getCurrentImage();
    }

    public ImageItem random() {
        state.setCurrentIndex(randomNav.nextIndex(state));
        return getCurrentImage();
    }

    public boolean isPlaying() {
        return state.isPlaying();
    }

    public void setPlaying(boolean playing) {
        state.setPlaying(playing);
    }

    public int getCurrentIndex() {
        return state.getCurrentIndex();
    }
}
