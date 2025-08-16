package mainpkg.demo13;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class Login {

    @javafx.fxml.FXML
    private TextField usernameTF;
    @javafx.fxml.FXML
    private TextField passwordTF;
    @javafx.fxml.FXML
    private Label errorL;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void createAnAccountOA(ActionEvent actionEvent) throws IOException {
        Parent root = null;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("createAccount.fxml"));
        root = (Parent) fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("Main Dashboard");
        stage.show();
    }

    @javafx.fxml.FXML
    public void loginOA(ActionEvent actionEvent) throws IOException {
        String username = usernameTF.getText();
        String password = passwordTF.getText();
        if (username.isEmpty() || password.isEmpty()) {
            errorL.setText("Please Fill All Data");
        } else if (username.equals("DD") && password.equals("12345678")) {
            Parent root = null;
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("designerDashboard.fxml"));
            root = (Parent) fxmlLoader.load();
            Scene scene = new Scene(root);
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Designer Dashboard");
            stage.show();
        } else if (username.equals("PO") && password.equals("12345678")) {
            Parent root = null;
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("printOperatorDashboard.fxml"));
            root = (Parent) fxmlLoader.load();
            Scene scene = new Scene(root);
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Print Operator Dashboard");
            stage.show();
        }

    }
}