package com.geese.caroussel.service;

import com.geese.caroussel.model.CarouselState;

public class previousNav implements navigation{
    @Override
    public int nextIndex(CarouselState state) {
        return (state.getCurrentIndex() - 1 + state.getTotalImages()) % state.getTotalImages();
    }
}
