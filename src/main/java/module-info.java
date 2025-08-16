module com.example.finalp {
    requires javafx.controls;
    requires javafx.fxml;

    // Main application
    opens com.example.finalp to javafx.fxml;
    exports com.example.finalp;

    // QC module
    opens com.example.finalp.Arrow.QC to javafx.fxml;
    exports com.example.finalp.Arrow.QC;

    // Delivery module
    opens com.example.finalp.Arrow.Delivery to javafx.fxml;
    exports com.example.finalp.Arrow.Delivery;

    // Model classes - add this new section
    opens com.example.finalp.Arrow to javafx.base;
    exports com.example.finalp.Arrow;

    // QC model classes
    opens com.example.finalp.Arrow.QCStaffModel to javafx.base;
    exports com.example.finalp.Arrow.QCStaffModel;

    // Other packages
    exports mainpkg.demo13;
    opens mainpkg.demo13 to javafx.fxml;
}