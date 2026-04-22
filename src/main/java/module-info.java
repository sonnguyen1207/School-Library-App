module com.oopfx {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.oopfx to javafx.fxml;
    exports com.oopfx;
}
