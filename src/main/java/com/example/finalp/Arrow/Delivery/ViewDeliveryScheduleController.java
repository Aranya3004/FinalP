package com.example.finalp.Arrow.Delivery;

import com.example.finalp.Arrow.DeliveryModel.ViewDeliverySchedule;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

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
}