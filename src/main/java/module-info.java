module com.example.finalp {
    requires javafx.controls;
    requires javafx.fxml;

    exports com.example.finalp;
    exports com.example.finalp.Arrow.QC_Staff;

    opens com.example.finalp.Arrow.QC to javafx.fxml;
    opens com.example.finalp.Arrow.QC_Staff to javafx.fxml;
}