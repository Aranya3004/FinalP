package com.example.finalp.Arrow.Delivery;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

public class ViewAssignedDeliveryController {

    @javafx.fxml.FXML
    private TableColumn <ViewAssignedDeliveryController,String> addressColumn;
    @javafx.fxml.FXML
    private TableColumn <ViewAssignedDeliveryController, String>contactColumn;
    @javafx.fxml.FXML
    private TableColumn <ViewAssignedDeliveryController,String>customerNameColumn;
    @javafx.fxml.FXML
    private TableColumn <ViewAssignedDeliveryController,String> orderIDColumn;
    @javafx.fxml.FXML
    private TableView <ViewAssignedDeliveryController>assignedDeliveryTV;

    @javafx.fxml.FXML
    public void initialize() {
        addressColumn.setCellValueFactory(new PropertyValueFactory<>(" "));
        contactColumn.setCellValueFactory(new PropertyValueFactory<>(" "));
        customerNameColumn.setCellValueFactory(new PropertyValueFactory<>(" "));
        orderIDColumn.setCellValueFactory(new PropertyValueFactory<>(" "));

    }
    private Parent root;
    private Stage stage;
    private Scene scene;

    @javafx.fxml.FXML
    public void homeOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/Arrow/Delivery/dashboard.fxml"));
        stage = (Stage) ((Node)actionEvent.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
    }

    @javafx.fxml.FXML
    public void confirmOrderOC(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void startDeliveryOC(ActionEvent actionEvent) {
    }
}
