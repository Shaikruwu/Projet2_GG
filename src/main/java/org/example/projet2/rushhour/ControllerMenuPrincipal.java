package org.example.projet2.rushhour;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.InputStream;

/**
 * Controller JavaFX ControllerMenuPrincipal.
 * <p>
 * Associe tout les éléments de l'interface à une fonction d'initialisation de jeu.
 * En cliquant l'image de chaque grille, la fonction pour initialiser le jeu dans RushHour est appelé.
 *
 * @author James Tran
 * @version 1.0
 * @see RushHour
 * @since 2026
 */

public class ControllerMenuPrincipal {
    @FXML
    ImageView imageFacile;
    @FXML
    ImageView imageMoyen;
    @FXML
    ImageView imageDifficile;

    /**
     * Récupère le fichier FXML de la fenêtre de jeu, initialise la fenêtre avec la difficulté en paramètre et ferme la fenêtre du menu principal.
     *
     * @param difficulte
     */
    private void ouvrirJeu(String difficulte) {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("interfaceJeu.fxml"));
        ControllerRushHour controller;
        Scene scene;
        Stage menuStage = (Stage) imageFacile.getScene().getWindow();

        try {
            scene = new Scene(fxmlLoader.load());
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }

        controller = fxmlLoader.getController();
        controller.loadJeu(difficulte);

        Stage stage = new Stage();
        InputStream resourceAsStream = getClass().getResourceAsStream("images/icone.png");
        assert resourceAsStream != null;
        stage.getIcons().add(new Image(resourceAsStream));
        stage.setScene(scene);
        stage.setResizable(false);
        stage.setTitle("Rush Hour");
        stage.show();
        menuStage.close();
    }

    /**
     * Associe chaque image avec la fonction pour initialiser le jeu selon leur difficulté
     */
    public void initialize() {
        imageFacile.setOnMouseClicked(e -> ouvrirJeu("facile"));
        imageMoyen.setOnMouseClicked(e -> ouvrirJeu("moyen"));
        imageDifficile.setOnMouseClicked(e -> ouvrirJeu("difficile"));
    }
}
