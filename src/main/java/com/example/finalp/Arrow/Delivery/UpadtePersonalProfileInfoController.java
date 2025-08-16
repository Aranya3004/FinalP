package com.example.finalp.Arrow.Delivery;

import com.example.finalp.Arrow.DeliveryModel.UpadtePersonalProfileInfo;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;

public class UpadtePersonalProfileInfoController {
    @javafx.fxml.FXML
    private TextField phoneTF;
    @javafx.fxml.FXML
    private TextField nameTF;
    @javafx.fxml.FXML
    private TextField addressTF;
    @javafx.fxml.FXML
    private Label savedInfoL;

    private Parent root;
    private Stage stage;
    private Scene scene;

    @javafx.fxml.FXML
    public void initialize() {
        nameTF.setText("Delivery Person");
        phoneTF.setText("0123456789");
        addressTF.setText("123 Delivery Street, City");
    }

    @javafx.fxml.FXML
    public void saveChangesOC(ActionEvent actionEvent) {
        String newPhone = phoneTF.getText();
        String newName = nameTF.getText();
        String newAddress = addressTF.getText();

        if (newName.isEmpty() || newPhone.isEmpty() || newAddress.isEmpty()) {
            savedInfoL.setText("Please fill all fields");
            return;
        }
        savedInfoL.setText("Profile updated successfully!\n" +
                "Name: " + newName + "\n" +
                "Phone: " + newPhone + "\n" +
                "Address: " + newAddress);
    }

    @javafx.fxml.FXML
    public void homeOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/Arrow/Delivery/dashboard.fxml"));
        stage = (Stage) ((Node)actionEvent.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}