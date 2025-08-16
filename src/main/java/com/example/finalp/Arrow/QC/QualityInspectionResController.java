package com.example.finalp.Arrow.QC;

import com.example.finalp.Arrow.BatchData;
import com.example.finalp.Arrow.QCStaffModel.ViewListBatchesInspection;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class QualityInspectionResController {

    @javafx.fxml.FXML
    private ComboBox<String> resultComboB;
    @javafx.fxml.FXML
    private TextArea inspectionNotesTA;
    @javafx.fxml.FXML
    private TextField batchIdTF;

    private Stage stage;
    private Scene scene;

    @javafx.fxml.FXML
    public void initialize() {
        if (resultComboB != null) {
            resultComboB.getItems().addAll("APPROVED", "REJECTED", "PENDING");
        }
    }

    @javafx.fxml.FXML
    public void submitOC(ActionEvent actionEvent) {
        String batchId = batchIdTF.getText().trim();
        String result = resultComboB.getValue();
        String notes = inspectionNotesTA.getText().trim();

        if (batchId.isEmpty() || result == null) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter Batch ID and select a result.");
            return;
        }

        boolean found = false;

        System.out.println("Looking for Batch ID: " + batchId); // debug
        for (ViewListBatchesInspection b : BatchData.getBatches()) {
            System.out.println("Existing batch: " + b.getBatchID()); // debug
            if (b.getBatchID().trim().equalsIgnoreCase(batchId)) {
                b.setStatus(result);
                found = true;
                showAlert(Alert.AlertType.INFORMATION, "Success",
                        "Updated Batch " + b.getBatchID() + " to " + b.getStatus() +
                                (notes.isEmpty() ? "" : "\nNotes: " + notes));
                break;
            }
        }

        if (!found) {
            showAlert(Alert.AlertType.ERROR, "Batch Not Found", "Batch ID not found in the system.");
        } else {

            batchIdTF.clear();
            inspectionNotesTA.clear();
            resultComboB.getSelectionModel().clearSelection();
        }
    }

    @javafx.fxml.FXML
    public void homeOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/finalp/Arrow/QC/dashboard.fxml"));
        stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }


    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
