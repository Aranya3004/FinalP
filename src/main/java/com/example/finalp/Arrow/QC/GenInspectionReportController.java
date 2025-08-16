package com.example.finalp.Arrow.QC;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class GenInspectionReportController {

    @FXML private TextArea reportShowTA;
    @FXML private DatePicker startDP;
    @FXML private DatePicker endDP;

    @FXML
    public void initialize() {

        if (startDP != null) {
            startDP.setValue(LocalDate.now().minusDays(7));
        }
        if (endDP != null) {
            endDP.setValue(LocalDate.now());
        }
    }

    @FXML
    public void fetchReportsOC() {
        try {

            if (startDP.getValue() == null || endDP.getValue() == null) {
                reportShowTA.setText("Please select both start and end dates");
                return;
            }

            if (startDP.getValue().isAfter(endDP.getValue())) {
                reportShowTA.setText("Error: Start date must be before end date");
                return;
            }


            String report = generateSampleReport();
            reportShowTA.setText(report);

        } catch (Exception e) {
            reportShowTA.setText("Error generating report:\n" + e.getMessage());
        }
    }

    private String generateSampleReport() {
        return String.format("INSPECTION REPORT\n\n" +
                        "Period: %s to %s\n\n" +
                        "Total batches inspected: 15\n" +
                        "Approved batches: 12 (80%%)\n" +
                        "Rejected batches: 3 (20%%)\n\n" +
                        "Top Quality Issues:\n" +
                        "1. Color variations (5 cases)\n" +
                        "2. Edge defects (3 cases)\n" +
                        "3. Printing errors (2 cases)",
                startDP.getValue(), endDP.getValue());
    }

    @FXML
    public void homeOC(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/finalp/Arrow/QC/dashboard.fxml"));
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
}