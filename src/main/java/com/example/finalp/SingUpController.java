package com.example.finalp;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class SingUpController
{
    @javafx.fxml.FXML
    private TextField phoneTF;
    @javafx.fxml.FXML
    private TextField emailTF;
    @javafx.fxml.FXML
    private TextField userNameTF;
    @javafx.fxml.FXML
    private TextField passwordTF;
    @javafx.fxml.FXML
    private CheckBox termAndConditionsCheckBox;
    @javafx.fxml.FXML
    private Label errorL;

    @javafx.fxml.FXML
    public void initialize() {


    }
    private Parent root;
    private Stage stage;
    private Scene scene;


    @javafx.fxml.FXML
    public void createAccountOC(ActionEvent actionEvent) throws IOException {

        String phone = phoneTF.getText();
        String email = emailTF.getText();
        String username = userNameTF.getText();
        String password = passwordTF.getText();
        Boolean termAndConditions = termAndConditionsCheckBox.isSelected();
        if (phone.isEmpty()||email.isEmpty()||username.isEmpty()||password.isEmpty()||!termAndConditions){
            errorL.setText("Please Fill All The Data");
        }
        else{
            Parent root = FXMLLoader.load(getClass().getResource("/login.fxml"));
            stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);


        }

    }

    @javafx.fxml.FXML
    public void backOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/login.fxml"));
        stage=(Stage) ((Node)actionEvent.getSource()).getScene().getWindow();
        scene =new Scene(root);
        stage.setScene(scene);
    }
}