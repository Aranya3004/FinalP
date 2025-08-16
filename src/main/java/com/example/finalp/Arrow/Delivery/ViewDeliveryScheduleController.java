package com.example.finalp.Arrow.Delivery;

import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.stream.Collectors;

import static com.example.finalp.Arrow.Delivery.dataStorage.deliveryDataArrayList;

public class ViewDeliveryScheduleController {

    @FXML
    private TableView<deliveryData> viewDeliveryScheduleTV;
    @FXML
    private TableColumn<deliveryData, String> deliveryIDColumn;
    @FXML
    private TableColumn<deliveryData, String> timeColumn;
    @FXML
    private TableColumn<deliveryData, String> addressColumn;
    @FXML
    private DatePicker selectDP;

    private Stage stage;
    private Scene scene;

    @FXML
    public void initialize() {
        // Setup TableColumns
        deliveryIDColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getBatchID())
        );
        timeColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getDeliveryDate().toString())
        );
        addressColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getAddress())
        );

        // Load all delivery data initially
        viewDeliveryScheduleTV.getItems().setAll(deliveryDataArrayList);

        // Listen to DatePicker changes
        selectDP.valueProperty().addListener((obs, oldDate, newDate) -> {
            if (newDate != null) {
                filterByDate(newDate);
            } else {
                viewDeliveryScheduleTV.getItems().setAll(deliveryDataArrayList);
            }
        });
    }

    private void filterByDate(LocalDate date) {
        viewDeliveryScheduleTV.getItems().setAll(
                deliveryDataArrayList.stream()
                        .filter(d -> d.getDeliveryDate().equals(date))
                        .collect(Collectors.toList())
        );
    }

    @FXML
    public void homeOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/Arrow/Delivery/dashboard.fxml"));
        stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
