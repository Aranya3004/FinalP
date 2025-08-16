package mainpkg.demo13;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class designer_Goal8_TransferFilesController {
    @FXML
    private ComboBox<String> selectPrintReadyFileCB;
    @FXML
    private Label confirmationLabel;
    @FXML
    public void initialize() {
        this.selectPrintReadyFileCB.getItems().addAll(new String[]{".jpg", ".png", ".pdf", ".docx", ".mp4"});
    }

    @FXML
    public void sendPrintOperatorOA(ActionEvent actionEvent) {
    }

    @FXML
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
}
