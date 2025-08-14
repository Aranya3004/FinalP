package com.example.finalp.Arrow.Delivery;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.IOException;

public class GenDeliverySumReportController
{
    @javafx.fxml.FXML
    private DatePicker startDP;
    @javafx.fxml.FXML
    private DatePicker endDP;
    @javafx.fxml.FXML
    private TextArea reportTA;

    @javafx.fxml.FXML
    public void initialize() {
    }
    private Parent root;
    private Stage stage;
    private Scene scene;

    @javafx.fxml.FXML
    public void generateOC(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void homeOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/Arrow/Delivery/dashboard.fxml"));
        stage = (Stage) ((Node)actionEvent.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
    }
}