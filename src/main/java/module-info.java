module colorchooser {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    opens colorchooser to javafx.fxml;
    exports colorchooser;
}
