package com.example.levelup;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.image.Image;

public class LevelUpApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(
                LevelUpApplication.class.getResource("levelup-view.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load(), 750, 500);

        scene.getStylesheets().add(
                LevelUpApplication.class.getResource("estilos.css").toExternalForm()
        );

        stage.getIcons().add(
                new Image(LevelUpApplication.class.getResourceAsStream("img/logo.png"))
        );

        stage.setTitle("LevelUp de Kike - Panel de administración");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
