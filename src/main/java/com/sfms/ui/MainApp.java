package main.java.com.sfms.ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/ui/main_view.fxml")
        );

        
        Scene scene = new Scene(loader.load(), 1200, 700);
        scene.getStylesheets().add(getClass().getResource("/ui/styles.css").toExternalForm());

        primaryStage.setTitle("Smart Factory Monitoring System");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(1000);
        primaryStage.setMinHeight(600);

        // primaryStage.getIcons().add(new Image(getClass().getResourceAsStream("/ui/icon.png")));

        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}