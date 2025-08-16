package com.example.finalp.Arrow.QC;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import java.io.IOException;

public class MonitorQualityTrendsController {
    @javafx.fxml.FXML
    private TextArea summaryTA;

    @javafx.fxml.FXML
    public void initialize() {

        summaryTA.setText("Loading quality trends...");
    }

    @javafx.fxml.FXML
    public void loadTrendsOC(ActionEvent actionEvent) {

        String trends = "QUALITY TRENDS (Last 30 days)\n\n" +
                "Approval Rate: 92%\n" +
                "Common Defects:\n" +
                "1. Color Variations (35%)\n" +
                "2. Cutting Issues (25%)\n" +
                "3. Printing Errors (20%)\n\n" +
                "Improvement Areas:\n" +
                "- Color consistency in batch B123\n" +
                "- Edge finishing in batch C456";

        summaryTA.setText(trends);
    }

    @javafx.fxml.FXML
    public void homeOC(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/finalp/Arrow/QC/dashboard.fxml"));
        Stage stage = (Stage) ((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
}