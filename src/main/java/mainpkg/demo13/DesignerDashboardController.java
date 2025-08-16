package mainpkg.demo13;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class DesignerDashboardController {
    @javafx.fxml.FXML
    public void exportFinalDesignOA(ActionEvent actionEvent) throws IOException {
        Parent root = null;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("designer_Goal6_ExportFinalDesign.fxml"));
        root = (Parent)fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("");
        stage.show();
    }

    @javafx.fxml.FXML
    public void uploadAssetsOA(ActionEvent actionEvent) throws IOException {
        Parent root = null;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("designer_Goal2_UploadDesignAssets.fxml"));
        root = (Parent)fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("");
        stage.show();
    }

    @javafx.fxml.FXML
    public void collectClientRequirementsOA(ActionEvent actionEvent) throws IOException {
        Parent root = null;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("designer_Goal3_CollectClientRequirements.fxml"));
        root = (Parent)fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("");
        stage.show();
    }

    @javafx.fxml.FXML
    public void createNewDesignOA(ActionEvent actionEvent) throws IOException {
        Parent root = null;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("designer_Goal1_CreateNewDesign.fxml"));
        root = (Parent)fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("");
        stage.show();
    }

    @javafx.fxml.FXML
    public void sendFilesPrintOperatorOA(ActionEvent actionEvent) throws IOException {
        Parent root = null;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("designer_Goal8_TransferFiles.fxml"));
        root = (Parent)fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("");
        stage.show();
    }

    @javafx.fxml.FXML
    public void reviseDesignOA(ActionEvent actionEvent) throws IOException {
        Parent root = null;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("designer_Goal4_ReviseDesign.fxml"));
        root = (Parent)fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("");
        stage.show();
    }

    @javafx.fxml.FXML
    public void preparePrintReadyFileOA(ActionEvent actionEvent) throws IOException {
        Parent root = null;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("designer_Goal7_PreparePrintReadyFile.fxml"));
        root = (Parent)fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("");
        stage.show();
    }


    @javafx.fxml.FXML
    public void editExistingDesignOA(ActionEvent actionEvent) throws IOException {   Parent root = null;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("designer_Goal5_EditExistingDesign.fxml"));
        root = (Parent)fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("");
        stage.show();
    }

    @javafx.fxml.FXML
    public void logOutOA(ActionEvent actionEvent) throws IOException {
        Parent root = null;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("login.fxml"));
        root = (Parent)fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("");
        stage.show();
    }
}
