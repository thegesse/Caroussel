package com.geese.caroussel.service;

import com.geese.caroussel.model.CarouselState;

import java.util.Random;

public class randomNav implements navigation{
    private final Random random;

    public randomNav() {
        this.random = new Random();
    }

    @Override
    public int nextIndex(CarouselState state) {
        int current = state.getCurrentIndex();
        int total = state.getTotalImages();

        if (total <= 1) return current;

        int next;
        do {
            next = random.nextInt(total);
        } while (next == current);
        return next;
    }
}
