package com.example.finalp.Arrow.QC;

import com.example.finalp.Arrow.QCStaffModel.ViewListBatchesInspection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

public class ViewListBatchesInspectionController {

    @FXML
    private TableView<ViewListBatchesInspection> viewListTV;

    @FXML
    private TableColumn<ViewListBatchesInspection, String> batchIDColumn;

    @FXML
    private TableColumn<ViewListBatchesInspection, String> productionDateColumn;

    @FXML
    private TableColumn<ViewListBatchesInspection, String> assignedInspectorColumn;

    @FXML
    private TableColumn<ViewListBatchesInspection, String> productTypeColumn;

    private Stage stage;
    private Scene scene;

    private final ObservableList<ViewListBatchesInspection> sampleData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        System.out.println("INITIALIZE CALLED!");


        batchIDColumn.setCellValueFactory(new PropertyValueFactory<>("batchID"));
        productionDateColumn.setCellValueFactory(new PropertyValueFactory<>("productionDate"));
        productTypeColumn.setCellValueFactory(new PropertyValueFactory<>("productType"));
        assignedInspectorColumn.setCellValueFactory(new PropertyValueFactory<>("assignedInspector"));


        sampleData.add(new ViewListBatchesInspection("B001", "2025-08-16", "Inspector A", "Card Type A"));
        sampleData.add(new ViewListBatchesInspection("B002", "2025-08-15", "Inspector B", "Card Type B"));
        sampleData.add(new ViewListBatchesInspection("B003", "2025-08-14", "Inspector C", "Card Type C"));


        viewListTV.setItems(sampleData);
    }

    @FXML
    public void homeOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/finalp/Arrow/QC/dashboard.fxml"));
        stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
