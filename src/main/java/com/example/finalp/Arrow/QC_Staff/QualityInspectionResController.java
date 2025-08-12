package com.example.finalp.Arrow.QC_Staff;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;

public class QualityInspectionResController
{
    @javafx.fxml.FXML
    private ComboBox <String>resultComboB;
    @javafx.fxml.FXML
    private ComboBox<String> batchIDComboB;
    @javafx.fxml.FXML
    private TextArea inspectionNotesTA;

    @javafx.fxml.FXML
    public void initialize() {
        resultComboB.getItems().addAll(" ");
        batchIDComboB.getItems().addAll(" ");
    }

    @javafx.fxml.FXML
    public void submitOC(ActionEvent actionEvent) {
    }
}