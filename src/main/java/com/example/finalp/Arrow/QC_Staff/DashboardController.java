package com.example.finalp.Arrow.QC_Staff;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class DashboardController
{
    @javafx.fxml.FXML
    public void initialize() {


    }
    private Parent root;
    private Stage stage;
    private Scene scene;

    @javafx.fxml.FXML
    public void MonitorTrendsOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/finalp/Arrow/QC/monitor-quality-trends.fxml"));
        stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        scene= new Scene(root);
        stage.setScene(scene);
    }

    @javafx.fxml.FXML
    public void viewBatchForInspectionOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/finalp/Arrow/QC/view-list-batches-inspection.fxml"));
        stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        scene= new Scene(root);
        stage.setScene(scene);
    }

    @javafx.fxml.FXML
    public void viewPastReportOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/finalp/Arrow/QC/view-prev-inspection-report.fxml"));
        stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        scene= new Scene(root);
        stage.setScene(scene);
    }

    @javafx.fxml.FXML
    public void editProfileOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/finalp/Arrow/QC/update-profile-info.fxml"));
        stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        scene= new Scene(root);
        stage.setScene(scene);
    }

    @javafx.fxml.FXML
    public void generateReportOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/finalp/Arrow/QC/gen-inspection-report.fxml"));
        stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        scene= new Scene(root);
        stage.setScene(scene);
    }

    @javafx.fxml.FXML
    public void signOutOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/login.fxml"));
        stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        scene= new Scene(root);
        stage.setScene(scene);
    }

    @javafx.fxml.FXML
    public void enterInspectionResultOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/finalp/Arrow/QC/quality-inspection-res.fxml"));
        stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        scene= new Scene(root);
        stage.setScene(scene);
    }

    @javafx.fxml.FXML
    public void submitDefectReportOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/finalp/Arrow/QC/sub-defective-batch-report.fxml"));
        stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        scene= new Scene(root);
        stage.setScene(scene);
    }
}