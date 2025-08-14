package com.example.finalp.Arrow.QC_Staff;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.IOException;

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
    private Parent root;
    private Stage stage;
    private Scene scene;

    @javafx.fxml.FXML
    public void submitOC(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void homeOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/finalp/Arrow/QC/dashboard.fxml"));
        stage = (Stage) ((Node)actionEvent.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
    }
}