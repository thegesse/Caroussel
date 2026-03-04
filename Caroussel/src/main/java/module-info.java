module com.geese.caroussel {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.geese.caroussel.controller to javafx.fxml;

    opens com.geese.caroussel.model to javafx.base;

    exports com.geese.caroussel;
}