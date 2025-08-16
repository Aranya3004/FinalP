package com.example.finalp.Arrow.Delivery;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

import static com.example.finalp.Arrow.Delivery.dataStorage.deliveryDataArrayList;

public class UpdateDeliveryStatusController {

    @FXML
    private TableView<deliveryData> deliveryTableView;

    @FXML
    private TableColumn<deliveryData, String> batchIDColumn;

    @FXML
    private TableColumn<deliveryData, String> customerColumn;

    @FXML
    private TableColumn<deliveryData, String> addressColumn;

    @FXML
    private TableColumn<deliveryData, String> statusColumn;

    @FXML
    private TextField batchIDTF;

    @FXML
    private Label errorL;

    private Stage stage;
    private Scene scene;

    @FXML
    public void initialize() {
        batchIDColumn.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("batchID"));
        customerColumn.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("customerName"));
        addressColumn.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("address"));
        statusColumn.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("status"));

        deliveryTableView.getItems().setAll(deliveryDataArrayList);
    }

    @FXML
    public void updateOC(ActionEvent event) {
        String batchIDInput = batchIDTF.getText().trim();

        if (batchIDInput.isEmpty()) {
            errorL.setText("Enter a Batch ID");
            return;
        }

        boolean found = false;
        for (deliveryData d : deliveryDataArrayList) {
            if (d.getBatchID().equalsIgnoreCase(batchIDInput)) {
                d.setStatus("Delivered");  // Update status
                deliveryTableView.refresh();
                errorL.setText("Updated successfully!");
                found = true;
                break;
            }
        }

        if (!found) {
            errorL.setText("Batch ID not found");
        }
    }

    @FXML
    public void homeOC(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/Arrow/Delivery/dashboard.fxml"));
        stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
