
package rsp_parquedediversiones;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Parent;

public class RSP_ParqueDeDiversiones extends Application {
 @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(
        getClass().getResource("/vista/view.FXML.fxml"));

        stage.setScene(new Scene(root));
        stage.setTitle("Parque de diversiones");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}