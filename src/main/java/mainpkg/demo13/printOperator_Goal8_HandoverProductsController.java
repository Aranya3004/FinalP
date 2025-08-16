package mainpkg.demo13;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class printOperator_Goal8_HandoverProductsController {

    @Deprecated
    public void submitHandoverOA(ActionEvent actionEvent) {
    }

    @Deprecated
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
    public void handoverFinishedProductsOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void schedulePrintOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void conductQualityCheckOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void notifyDesignerOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handlePrintErrorsOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void logOutOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void downloadDesignFilesOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void printerSettingsOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void assignedJobsOA(ActionEvent actionEvent) {
    }
}
