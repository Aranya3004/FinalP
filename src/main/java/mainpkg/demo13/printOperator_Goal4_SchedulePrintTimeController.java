package mainpkg.demo13;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class printOperator_Goal4_SchedulePrintTimeController {
    @javafx.fxml.FXML
    private ComboBox chooseTimeSlotCB;
    @javafx.fxml.FXML
    private DatePicker chooseTimeSlotDP;
    @javafx.fxml.FXML
    private Label confirmationLabel;
    @javafx.fxml.FXML
    private ComboBox selectJobCB;

    @javafx.fxml.FXML
    public void bookSlotOA(ActionEvent actionEvent) {
    }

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
}
