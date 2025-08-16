package com.example.finalp.Arrow.Delivery;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class DashboardController {

    @FXML
    void loadScreen(String fxmlFile, ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource(fxmlFile));
        Stage stage = (Stage) ((javafx.scene.Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    // Make sure these method names match exactly what's in your FXML
    @FXML public void viewAssignedDeliveriesOC(ActionEvent event) throws IOException {
        loadScreen("/Arrow/Delivery/view-assigned-delivery.fxml", event);
    }

    @FXML public void updateDeliveryStatusOC(ActionEvent event) throws IOException {
        loadScreen("/Arrow/Delivery/update-delivery-status.fxml", event);
    }

    @FXML public void viewDeliveryScheduleOC(ActionEvent event) throws IOException {
        loadScreen("/Arrow/Delivery/view-delivery-schedule.fxml", event);
    }

    @FXML public void reportDeliveryIssuesOC(ActionEvent event) throws IOException {
        loadScreen("/Arrow/Delivery/report-delivery-issues.fxml", event);
    }

    @FXML public void generateDeliveryReportOC(ActionEvent event) throws IOException {
        loadScreen("/Arrow/Delivery/gen-delivery-sum-report.fxml", event);
    }

    @FXML public void viewDeliveryPerformanceMetricsOC(ActionEvent event) throws IOException {
        loadScreen("/Arrow/Delivery/view-delivery-per-metrics.fxml", event);
    }

    @FXML public void updatePersonalProfileInfoOC(ActionEvent event) throws IOException {
        loadScreen("/Arrow/Delivery/update-personal-profile-info.fxml", event);
    }

    @FXML public void signOutOC(ActionEvent event) throws IOException {
        loadScreen("/login.fxml", event);
    }
}