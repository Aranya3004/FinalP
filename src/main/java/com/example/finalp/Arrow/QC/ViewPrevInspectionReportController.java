package com.example.finalp.Arrow.QC;

import com.example.finalp.Arrow.InspectionResultData;
import com.example.finalp.Arrow.QCStaffModel.ViewPervInspectionReport;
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
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

public class ViewPrevInspectionReportController {

    @FXML
    private TableView<ViewPervInspectionReport> inpectionReportTV;
    @FXML
    private TableColumn<ViewPervInspectionReport, String> batchIDColumn;
    @FXML
    private TableColumn<ViewPervInspectionReport, String> resultColumn;
    @FXML
    private TableColumn<ViewPervInspectionReport, String> notesColumn;
    @FXML
    private TextField batchIdTF;

    private Parent root;
    private Stage stage;
    private Scene scene;

    @FXML
    public void initialize() {
        batchIDColumn.setCellValueFactory(new PropertyValueFactory<>("batchID"));
        resultColumn.setCellValueFactory(new PropertyValueFactory<>("result"));
        notesColumn.setCellValueFactory(new PropertyValueFactory<>("inspectionNotes"));


        ObservableList<ViewPervInspectionReport> results =
                FXCollections.observableArrayList(InspectionResultData.getInspectionResults());

        inpectionReportTV.setItems(results);
    }

    @FXML
    public void fetchReportsOC(ActionEvent actionEvent) {

        String batchId = batchIdTF.getText();
        ObservableList<ViewPervInspectionReport> filtered =
                FXCollections.observableArrayList();

        for (ViewPervInspectionReport r : InspectionResultData.getInspectionResults()) {
            if (batchId == null || batchId.isEmpty() || r.getBatchID().equals(batchId)) {
                filtered.add(r);
            }
        }
        inpectionReportTV.setItems(filtered);
    }

    @FXML
    public void homeOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/finalp/Arrow/QC/dashboard.fxml"));
        stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
    }

    @FXML
    public void requestReprintOC(ActionEvent actionEvent) {

    }
}
