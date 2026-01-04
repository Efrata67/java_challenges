package com.example.chapter3_challenge_brandedweatherwidget;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        // Increased size to fit the weather widget layout comfortably
        Scene scene = new Scene(fxmlLoader.load(), 400, 600);
        stage.setTitle("EcoLife Weather Widget");
        stage.setScene(scene);
        stage.show();
    }
}
