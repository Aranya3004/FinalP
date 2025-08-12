package com.example.finalp.Arrow.QC_Staff;

import com.example.finalp.Arrow.QCStaffModel.ViewListBatchesInspection;
import com.example.finalp.Arrow.QCStaffModel.ViewPervInspectionReport;
import javafx.event.ActionEvent;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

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

    @javafx.fxml.FXML
    public void fetchReportsOC(ActionEvent actionEvent) {

    }
}