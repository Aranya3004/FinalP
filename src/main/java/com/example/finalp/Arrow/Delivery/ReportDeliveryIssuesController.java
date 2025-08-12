package com.example.finalp.Arrow.Delivery;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;

public class ReportDeliveryIssuesController
{
    @javafx.fxml.FXML
    private ComboBox < String > deliveryIDComboB;
    @javafx.fxml.FXML
    private TextArea issueDescriptionTA;

    @javafx.fxml.FXML
    public void initialize() {
        deliveryIDComboB.getItems().addAll("");
    }

    @javafx.fxml.FXML
    public void submitOC(ActionEvent actionEvent) {
    }
}