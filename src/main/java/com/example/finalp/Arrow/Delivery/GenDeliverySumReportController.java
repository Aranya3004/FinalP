package com.example.finalp.Arrow.Delivery;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.stream.Collectors;

import static com.example.finalp.Arrow.Delivery.dataStorage.deliveryDataArrayList;

public class GenDeliverySumReportController {

    @javafx.fxml.FXML
    private TextField batchIDTF;
    @javafx.fxml.FXML
    private TableColumn<deliveryData, String> batchIDCol;
    @javafx.fxml.FXML
    private TableView<deliveryData> tableView;
    @javafx.fxml.FXML
    private TableColumn<deliveryData, String> reportCol;

    private Parent root;
    private Stage stage;
    private Scene scene;

    @javafx.fxml.FXML
    public void initialize() {
        batchIDCol.setCellValueFactory(new PropertyValueFactory<>("batchID"));
        reportCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        tableView.getItems().addAll(deliveryDataArrayList);
    }

    @FXML
    public void generateOC(ActionEvent actionEvent) {
        String searchID = batchIDTF.getText().trim();

        if (!searchID.isEmpty()) {
            tableView.getItems().clear();
            tableView.getItems().addAll(deliveryDataArrayList.stream()
                    .filter(d -> d.getBatchID().equalsIgnoreCase(searchID))
                    .collect(Collectors.toList()));
        } else {

            tableView.getItems().clear();
            tableView.getItems().addAll(deliveryDataArrayList);
        }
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