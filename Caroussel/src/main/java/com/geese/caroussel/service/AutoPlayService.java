package com.geese.caroussel.service;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import java.util.function.Consumer;

public class AutoPlayService {
    private static final double interval_seconds = 5.0;

    private final Timeline timeline;
    private final Consumer<Void> onTick;

    public AutoPlayService(Consumer<Void> onTick) {
        this.onTick = onTick;
        this.timeline = new Timeline(
                new KeyFrame(Duration.seconds(interval_seconds), e -> tick())

        );
    }

    private void tick() {
        onTick.accept(null);
    }

    public void start() {
        timeline.play();
    }
    public void stop() {
        timeline.stop();
    }

    public boolean isRunning() {
        return timeline.getStatus() == Timeline.Status.RUNNING;
    }
}
