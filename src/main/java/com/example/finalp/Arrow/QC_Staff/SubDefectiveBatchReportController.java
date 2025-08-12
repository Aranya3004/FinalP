package com.example.finalp.Arrow.QC_Staff;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;

public class SubDefectiveBatchReportController
{
    @javafx.fxml.FXML
    private ComboBox<String> batchIDComboB;
    @javafx.fxml.FXML
    private TextArea defectDescriptionTA;

    @javafx.fxml.FXML
    public void initialize() {
        batchIDComboB.getItems().addAll("");
    }

    @javafx.fxml.FXML
    public void submitReportOC(ActionEvent actionEvent) {
    }
}