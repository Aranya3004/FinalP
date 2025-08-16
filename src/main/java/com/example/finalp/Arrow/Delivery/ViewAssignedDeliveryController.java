package com.example.finalp.Arrow.Delivery;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

import static com.example.finalp.Arrow.Delivery.dataStorage.deliveryDataArrayList;

public class ViewAssignedDeliveryController {
    @FXML private TableView<deliveryData> assignedDeliveryTV;
    @FXML private TableColumn<deliveryData, String> orderIDColumn;
    @FXML private TableColumn<deliveryData, String> addressColumn;
    @FXML private TableColumn<deliveryData, String> customerNameColumn;
    @FXML private TableColumn<deliveryData, String> contactColumn;
    @FXML private TextField batchIDTF;
    @FXML private Label errorL;

    @FXML
    public void initialize() {
        orderIDColumn.setCellValueFactory(new PropertyValueFactory<>("batchID"));
        addressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));
        customerNameColumn.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        contactColumn.setCellValueFactory(new PropertyValueFactory<>("contact"));

        assignedDeliveryTV.getItems().addAll(deliveryDataArrayList);
    }

    @FXML
    public void confirmOrderOC(ActionEvent event) {
        String batchID = batchIDTF.getText().trim();
        if (batchID.isEmpty()) {
            errorL.setText("Please enter a Batch ID");
            return;
        }

        boolean found = false;
        for (deliveryData delivery : deliveryDataArrayList) {
            if (delivery.getBatchID().equalsIgnoreCase(batchID)) {
                delivery.setStatus("CONFIRMED");
                found = true;
                break;
            }
        }

        if (found) {
            errorL.setText("Order " + batchID + " confirmed!");
            assignedDeliveryTV.refresh();
        } else {
            errorL.setText("Batch ID not found");
        }
    }

    @FXML
    public void homeOC(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/Arrow/Delivery/dashboard.fxml"));
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
}