package com.example.finalp.Arrow.Delivery;

import com.example.finalp.Arrow.DeliveryModel.ViewDeliverySchedule;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

public class ViewDeliveryScheduleController
{
    @javafx.fxml.FXML
    private TableColumn <ViewDeliverySchedule, String> timeColumn;
    @javafx.fxml.FXML
    private TableColumn<ViewDeliverySchedule,String> addressColumn;
    @javafx.fxml.FXML
    private TableView <ViewDeliverySchedule> viewDeliveryScheduleTV;
    @javafx.fxml.FXML
    private TableColumn<ViewDeliverySchedule,String> DeliveryIDColumn;
    @javafx.fxml.FXML
    private DatePicker selectDP;

    @javafx.fxml.FXML
    public void initialize() {
        timeColumn.setCellValueFactory(new PropertyValueFactory<>("time"));
        addressColumn.setCellValueFactory( new PropertyValueFactory<>(" "));
        DeliveryIDColumn.setCellValueFactory(new PropertyValueFactory<>(" "));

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
}