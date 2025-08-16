package mainpkg.demo13;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.io.IOException;

public class designer_Goal2_UploadDesignAssetsController {
    @javafx.fxml.FXML
    private TableView assetsTV;
    @javafx.fxml.FXML
    private TableColumn nameTC;
    @javafx.fxml.FXML
    private TableColumn statusTC;
    @javafx.fxml.FXML
    private TableColumn sizeTC;
    @javafx.fxml.FXML
    private TableColumn TypeTC;

    @javafx.fxml.FXML
    public void cancelOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void selectFilesOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void removeSelectedOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void uploadOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void HomeOA(ActionEvent actionEvent) throws IOException {
        Parent root = null;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("designerDashboard.fxml"));
        root = (Parent)fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("Dashboard");
        stage.show();
    }

    @javafx.fxml.FXML
    public void clearListOA(ActionEvent actionEvent) {
    }
}
