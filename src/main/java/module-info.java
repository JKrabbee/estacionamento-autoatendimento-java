module feevale {
    requires javafx.controls;
    requires javafx.fxml;

    opens feevale to javafx.fxml;
    exports feevale;
}
