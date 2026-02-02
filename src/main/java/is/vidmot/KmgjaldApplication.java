package is.vidmot;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class KmgjaldApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(
                KmgjaldApplication.class.getResource("/is/vidmot/kmgjald-view.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load());
        scene.getStylesheets().add(
                KmgjaldApplication.class.getResource("/is/vidmot/kmgjald.css").toExternalForm()
        );

        stage.setTitle("Kílómetragjald");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
