package com.example.finalp.Arrow.QC;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;

public class SubDefectiveBatchReportController {
    @javafx.fxml.FXML
    private TextArea defectDescriptionTA;
    @javafx.fxml.FXML
    private TextField batchIdTF;

    @javafx.fxml.FXML
    public void initialize() {

    }

    @javafx.fxml.FXML
    public void submitReportOC(ActionEvent actionEvent) {
        String batchId = batchIdTF.getText().trim();
        String description = defectDescriptionTA.getText().trim();

        if (batchId.isEmpty() || description.isEmpty()) {
            showAlert("Error", "Please enter Batch ID and defect description");
            return;
        }

        showAlert("Success", "Defect report submitted for batch " + batchId);


        batchIdTF.clear();
        defectDescriptionTA.clear();
    }

    @javafx.fxml.FXML
    public void homeOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/finalp/Arrow/QC/dashboard.fxml"));
        Stage stage = (Stage) ((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}