package com.example.finalp.Arrow.QC_Staff;

import com.example.finalp.Arrow.QCStaffModel.ViewListBatchesInspection;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class ViewListBatchesInspectionController
{
    @javafx.fxml.FXML
    private TableView<ViewListBatchesInspection> viewListTV;
    @javafx.fxml.FXML
    private TableColumn<ViewListBatchesInspection ,String> batchIDColumn;
    @javafx.fxml.FXML
    private TableColumn <ViewListBatchesInspection, String>productionDateColumn;
    @javafx.fxml.FXML
    private TableColumn<ViewListBatchesInspection, String> assignedInspectorColumn;
    @javafx.fxml.FXML
    private TableColumn<ViewListBatchesInspection,String> productTypeColumn;

    @javafx.fxml.FXML
    public void initialize() {
        batchIDColumn.setCellValueFactory(new PropertyValueFactory<>(" "));
        productionDateColumn.setCellValueFactory(new PropertyValueFactory<>(" "));
        productTypeColumn.setCellValueFactory(new PropertyValueFactory<>(" "));
        assignedInspectorColumn.setCellValueFactory(new PropertyValueFactory<>(" "));

    }
}