package com.example.finalp.Arrow.Delivery;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;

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

    @javafx.fxml.FXML
    public void updateOC(ActionEvent actionEvent) {
    }
}