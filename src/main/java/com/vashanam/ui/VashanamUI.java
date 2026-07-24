package com.vashanam.ui;

import com.vashanam.VashanamApplication;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class VashanamUI extends Application {

    @Override
    public void start(Stage stage) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/Main.fxml")
            );

            // Spring creates MainController
            loader.setControllerFactory(
                    VashanamApplication.context::getBean
            );

            Scene scene = new Scene(loader.load());

            stage.setTitle("Vashanam AI Music Assistant");
            stage.setScene(scene);
            stage.show();

            System.out.println("UI Loaded Successfully");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}