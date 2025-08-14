
module com.example.finalp {
        requires javafx.controls;
        requires javafx.fxml;

        // Base package for main app classes
        opens com.example.finalp to javafx.fxml;
        exports com.example.finalp;

        // All Arrow.* packages — reflection + API access

    opens com.example.finalp.Arrow.QC_Staff to javafx.fxml;
        exports com.example.finalp.Arrow.QC_Staff;

        opens com.example.finalp.Arrow.Delivery to javafx.fxml;
        exports com.example.finalp.Arrow.Delivery;

        // Add more roles here if needed
        // opens com.example.finalp.Arrow.Admin to javafx.fxml;
        // exports com.example.finalp.Arrow.Admin;
}

