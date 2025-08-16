package com.example.finalp.Arrow.Delivery;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

import static com.example.finalp.Arrow.Delivery.dataStorage.deliveryDataArrayList;

public class ReportDeliveryIssuesController {

    @javafx.fxml.FXML
    private TextArea issueDescriptionTA;
    @javafx.fxml.FXML
    private TextField batchIdTF;
    @javafx.fxml.FXML
    private Label errorLabel;

    private Parent root;
    private Stage stage;
    private Scene scene;

    @javafx.fxml.FXML
    public void initialize() {}

    @javafx.fxml.FXML
    public void submitOC(ActionEvent actionEvent) {
        String batchID = batchIdTF.getText().trim();
        String issueText = issueDescriptionTA.getText().trim();

        if (batchID.isEmpty() || issueText.isEmpty()) {
            errorLabel.setText("Please enter Batch ID and Issue description.");
            return;
        }

        boolean found = false;
        for (deliveryData d : deliveryDataArrayList) {
            if (d.getBatchID().equalsIgnoreCase(batchID)) {
                d.setIssue(issueText);
                found = true;
                errorLabel.setText("Issue reported for Batch: " + batchID);
                break;
            }
        }

        if (!found) {
            errorLabel.setText("Batch ID not found.");
        }

        batchIdTF.clear();
        issueDescriptionTA.clear();
    }

    @javafx.fxml.FXML
    public void homeOC(ActionEvent actionEvent) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/Arrow/Delivery/dashboard.fxml"));
        stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}