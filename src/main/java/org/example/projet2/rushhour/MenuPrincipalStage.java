package org.example.projet2.rushhour;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.InputStream;

/**
 * Initialise le stage et la scène JavaFX, affiche l'interface et lance le programme.
 * <p>
 *
 * @author James Tran
 * @version 1.0
 * @since 2026
 */

public class MenuPrincipalStage extends Application {
    FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("menuPrincipal.fxml"));
    ControllerMenuPrincipal controller;

    public void start(Stage primaryStage) throws IOException {
        Scene scene = new Scene(fxmlLoader.load());
        controller = fxmlLoader.getController();

        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        InputStream resourceAsStream = getClass().getResourceAsStream("images/icone.png");
        assert resourceAsStream != null;
        primaryStage.getIcons().add(new Image(resourceAsStream));
        primaryStage.setTitle("Rush Hour - James Tran");
        primaryStage.show();

    }

    public static void main(String[] args) {
        launch(MenuPrincipalStage.class, args);
    }

    public void run() {
    }
}
