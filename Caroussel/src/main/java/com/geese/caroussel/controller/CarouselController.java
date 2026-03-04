package com.geese.caroussel.controller;

import com.geese.caroussel.manager.CarouselManager;
import com.geese.caroussel.model.ImageItem;
import com.geese.caroussel.service.AutoPlayService;
import com.geese.caroussel.service.ImageProvider;
import com.geese.caroussel.service.LocalImageProvider;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.util.ResourceBundle;

public class CarouselController implements Initializable {
    @FXML private ImageView imageView;
    @FXML private Label captionLabel;
    @FXML private Button prevButton;
    @FXML private Button nextButton;
    @FXML private Button playButton;
    @FXML private Button randomButton;

    private CarouselManager carouselManager;
    private AutoPlayService autoPlayService;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        initializeServices();
        setupEventHandlers();
        displayImage(carouselManager.getCurrentImage());
    }

    private void initializeServices() {
        ImageProvider provider = new LocalImageProvider();
        this.carouselManager = new CarouselManager(provider);
        this.autoPlayService = new AutoPlayService(v -> handleNext());
    }

    private void setupEventHandlers() {
        prevButton.setOnAction(event -> handlePrevious());
        nextButton.setOnAction(event -> handleNext());
        playButton.setOnAction(event -> handlePlayToggle());
        randomButton.setOnAction(event -> handleRandom());
    }

    private void handlePrevious() {
        stopAutoPlay();
        displayImage(carouselManager.previous());
    }
    private void handleNext() {
        displayImage(carouselManager.next());
    }
    private void handlePlayToggle() {
        if (carouselManager.isPlaying()) {
            stopAutoPlay();
        } else {
            startAutoPlay();
        }
    }
    private void startAutoPlay() {
        carouselManager.setPlaying(true);
        playButton.setText("Pause");
        autoPlayService.start();
    }

    private void stopAutoPlay() {
        carouselManager.setPlaying(false);
        playButton.setText("Play");
        autoPlayService.stop();
    }

    private void handleRandom() {
        stopAutoPlay();
        displayImage(carouselManager.random());
    }
    private void displayImage(ImageItem item) {
        try {
            Image image = new Image(getClass().getResourceAsStream(item.getImagePath()));
            imageView.setImage(image);
            captionLabel.setText(item.getCaption());
        } catch (Exception e) {
            handleImageError(item);
        }
    }

    private void handleImageError(ImageItem image) {
        captionLabel.setText(image.getCaption());
        imageView.setImage(null);
    }
}
