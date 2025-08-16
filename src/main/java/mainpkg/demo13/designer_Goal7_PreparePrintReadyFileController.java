package mainpkg.demo13;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class designer_Goal7_PreparePrintReadyFileController {
    @javafx.fxml.FXML
    private ComboBox<String> colorModeCB;
    @javafx.fxml.FXML
    private Label confirmationLabel;
    @javafx.fxml.FXML
    private ComboBox<String> selectFileCB;

    public void initialize() {
        this.colorModeCB.getItems().addAll(new String[]{"Red", "Blue", "Green", "Yellow", "Pink", "Orange", "Purple", "Brown", "Gray", "Cyan"});
        this.selectFileCB.getItems().addAll(new String[]{".jpg", ".png", ".pdf", ".docx", ".mp4"});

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
    public void finalizeOA(ActionEvent actionEvent) {
    }
}
