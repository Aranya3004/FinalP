package com.example.finalp.Arrow.QC_Staff;

import com.example.finalp.Arrow.QCStaffModel.ViewListBatchesInspection;
import com.example.finalp.Arrow.QCStaffModel.ViewPervInspectionReport;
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

public class ViewPrevInspectionReportController
{
    @javafx.fxml.FXML
    private TableColumn <ViewPervInspectionReport, String> notesColumn;
    @javafx.fxml.FXML
    private TableColumn <ViewPervInspectionReport, String>resultColumn;
    @javafx.fxml.FXML
    private TableView <ViewPervInspectionReport> inpectionReportTV;
    @javafx.fxml.FXML
    private TableColumn <ViewListBatchesInspection, String>batchIDColumn;
    @javafx.fxml.FXML
    private DatePicker selectDateDP;

    @javafx.fxml.FXML
    public void initialize() {
        notesColumn.setCellValueFactory(new PropertyValueFactory<>(" "));
        resultColumn.setCellValueFactory(new PropertyValueFactory<>( " "));
        batchIDColumn.setCellValueFactory(new PropertyValueFactory<>(" "));

    }
    private Parent root;
    private Stage stage;
    private Scene scene;

    @javafx.fxml.FXML
    public void fetchReportsOC(ActionEvent actionEvent) {

    }

    @javafx.fxml.FXML
    public void homeOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/finalp/Arrow/QC/dashboard.fxml"));
        stage = (Stage) ((Node)actionEvent.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
    }
}