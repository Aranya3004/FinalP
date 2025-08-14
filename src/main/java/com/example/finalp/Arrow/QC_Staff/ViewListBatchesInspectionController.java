package com.example.finalp.Arrow.QC_Staff;

import com.example.finalp.Arrow.QCStaffModel.ViewListBatchesInspection;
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
    private Parent root;
    private Stage stage;
    private Scene scene;

    @javafx.fxml.FXML
    public void homeOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/finalp/Arrow/QC/dashboard.fxml"));
        stage = (Stage) ((Node)actionEvent.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
    }
}