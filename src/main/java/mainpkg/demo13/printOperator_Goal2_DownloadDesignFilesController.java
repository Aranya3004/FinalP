package mainpkg.demo13;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.io.IOException;

public class printOperator_Goal2_DownloadDesignFilesController {
    @javafx.fxml.FXML
    private TableColumn sizeColumn;
    @javafx.fxml.FXML
    private TableColumn titleColumn;
    @javafx.fxml.FXML
    private Button downloadBtn;
    @javafx.fxml.FXML
    private TableView designTable;
    @javafx.fxml.FXML
    private TableColumn formatColumn;
    @javafx.fxml.FXML
    private ComboBox jobCombo;
    @javafx.fxml.FXML
    private TableColumn idColumn;

    @javafx.fxml.FXML
    public void HomeOA(ActionEvent actionEvent) throws IOException {
        Parent root = null;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("printOperatorDashboard.fxml"));
        root = (Parent) fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("Print Operator Dashboard");
        stage.show();
    }

    @javafx.fxml.FXML
    public void handleDownloadFiles(ActionEvent actionEvent) {
    }
}
