package org.mrdarkimc.notanotherstringjoiner;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;



import java.io.IOException;


public class NotAnotherStringJoiner extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(NotAnotherStringJoiner.class.getResource("NASJMain.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 853, 546);
        stage.setTitle("Not Another String Joiner. Powered by mrdarkimc");
        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args) throws IOException {
        launch();
    }
}