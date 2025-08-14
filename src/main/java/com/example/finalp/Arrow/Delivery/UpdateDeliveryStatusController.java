package com.example.finalp.Arrow.Delivery;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.stage.Stage;

import java.io.IOException;

public class UpdateDeliveryStatusController
{
    @javafx.fxml.FXML
    private ComboBox <String>deliveryIDComboB;
    @javafx.fxml.FXML
    private DatePicker deliveryDP;
    @javafx.fxml.FXML
    private ComboBox <String>StatusComboB;

    @javafx.fxml.FXML
    public void initialize() {
        deliveryIDComboB.getItems().addAll("");
        StatusComboB.getItems().addAll("");
    }
    private Parent root;
    private Stage stage;
    private Scene scene;

    @javafx.fxml.FXML
    public void updateOC(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void homeOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/Arrow/Delivery/dashboard.fxml"));
        stage = (Stage) ((Node)actionEvent.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
    }
}