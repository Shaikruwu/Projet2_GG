package org.example.projet2.matrice;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Initialise le stage et la scène JavaFX et affiche l'interface.
 *
 * @author James Tran
 * @version 1.0
 * @since 2026
 */
public class MatriceStage extends Application {
    FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Matrice.fxml"));
    ControllerMatrice controller;

    public void start(Stage primaryStage) throws IOException {
        Scene scene = new Scene(fxmlLoader.load());
        controller = fxmlLoader.getController();

        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.setTitle("Partie 2: Les matrices");
        primaryStage.show();
    }
}
