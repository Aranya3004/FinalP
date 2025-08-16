package com.example.finalp;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LogInController
{
    @javafx.fxml.FXML
    private TextField userNameTF;
    @javafx.fxml.FXML
    private Label errorL;
    @javafx.fxml.FXML
    private PasswordField passwordTF;

    @javafx.fxml.FXML
    public void initialize() {

    }

    private Parent root;
    private Stage stage;
    private Scene scene;

    @javafx.fxml.FXML
    public void createAnAccountOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/signup.fxml"));
        stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
    }

    @javafx.fxml.FXML
    public void loginOC(ActionEvent actionEvent) throws IOException {
        String username = userNameTF.getText();
        String password = passwordTF.getText();
        if (username.isEmpty()||password.isEmpty()){
            errorL.setText("Please Fill All Data");
        }
        else if (username.equals("QC") && password.equals("1234") ){
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/finalp/Arrow/QC/dashboard.fxml"));
            stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
        }
        else if (username.equals("DELIVERY") && password.equals("1234") ){
            Parent root = FXMLLoader.load(getClass().getResource("/Arrow/Delivery/dashboard.fxml"));
            stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
        }
        else if (username.equals("DD") && password.equals("1234") ){
            Parent root = FXMLLoader.load(getClass().getResource("/mainpkg.demo13/designerDashboard.fxml"));
            stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
        }
        else if (username.equals("PO") && password.equals("1234") ) {
            Parent root = FXMLLoader.load(getClass().getResource("/mainpkg.demo13/printOperatorDashboard.fxml"));
            stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
        }
    }
}
