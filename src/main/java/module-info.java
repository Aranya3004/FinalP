module com.example.finalp {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.finalp to javafx.fxml;
    exports com.example.finalp;
}
