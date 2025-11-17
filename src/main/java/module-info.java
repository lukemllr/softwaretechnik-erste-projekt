module com.example.test_softwaretechnik_fx {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires javafx.graphics;


    opens com.example.test_softwaretechnik_fx to javafx.fxml;
    exports com.example.test_softwaretechnik_fx;
}