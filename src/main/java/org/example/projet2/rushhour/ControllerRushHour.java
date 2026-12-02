package org.example.projet2.rushhour;

import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;

/**
 * Controller JavaFX ControllerRushHour.
 * <p>
 * Associe tout les éléments de l'interface à leurs fonctions respectives. Contient aussi toutes les méthodes qui gère
 * les éléments de la fenêtre intéragissable par l'utilisateur.
 *
 * @author James Tran
 * @version 1.0
 * @see RushHour
 * @since 2026
 */

public class ControllerRushHour {

    @FXML
    GridPane gridPane;
    @FXML
    Label lblReset;
    @FXML
    Label retour;

    @FXML
    Label lblChrono;
    @FXML
    Label coups;

    private Thread threadChrono;
    RushHour rushHour;
    Vehicule vehiculeSelectionee;
    String difficulte;
    int temps;
    int nbCoups;

    /**
     * Associe les éléments visuels à leurs fonctions (boutons, véhicules), ajoute les ImageView des véhicules dans le
     * GridPane et commence le chronomètre.
     *
     * @param difficulte
     */
    public void loadJeu(String difficulte) {
        this.difficulte = difficulte;
        rushHour = new RushHour(difficulte);
        retour.setOnMouseClicked(e -> retourMenuPrincipal());
        lblReset.setOnMouseClicked(e -> resetJeu());

        ArrayList<Vehicule> listeVehicule = rushHour.getListeVehicule();
        for (Vehicule i : listeVehicule) {
            if (i.getDirection() == EnumDirection.H) {
                gridPane.add(i.getImageView(), i.getPosX(), i.getPosY(), i.getLongueur(), 1);
            } else if (i.getDirection() == EnumDirection.V) {
                gridPane.add(i.getImageView(), i.getPosX(), i.getPosY(), 1, i.getLongueur());
            }
        }

        //Selection de véhicule
        for (Vehicule i : rushHour.getListeVehicule()) {
            i.getImageView().addEventHandler(MouseEvent.MOUSE_CLICKED, new EventHandler<MouseEvent>() {
                @Override
                public void handle(MouseEvent event) {
                    i.getImageView().requestFocus();
                    selectionVehicule(i);
                }
            });

            i.getImageView().setOnKeyPressed(e -> {
                deplacementVehicule(i, e.getCode());
            });
        }

        // Début chronomètre
        threadChrono = new Thread(this::gestionTemps);
        threadChrono.setDaemon(true);
        threadChrono.start();

    }

    /**
     * Selectionner le véhicule en rafraichissant vehiculeSelectionee et ajoute un effet glow sur les bordures du véhicule.
     *
     * @param vehicule
     */

    public void selectionVehicule(Vehicule vehicule) {
        if (vehiculeSelectionee != null) {
            vehiculeSelectionee.getImageView().setEffect(null);
        }

        vehiculeSelectionee = vehicule;
        DropShadow glow = new DropShadow();
        glow.setColor(Color.GOLD);
        glow.setRadius(15);
        glow.setSpread(0.6);

        vehicule.getImageView().setEffect(glow);
    }

    /**
     * Gestion du movement d'un véhicule.
     * <p>
     * Lorsqu'un véhicule est selectionné et qu'une touche valide est utilisée, vérifie si le véhicule est dans la
     * bonne direction et il peut se déplacer dans la cellule désirée. Si oui, on met à jour sa position, on
     * incrémente nbCoups, on rafraichi son Label et on fait jouer l'animation. Vérifie après si la partie a été gagnée.
     *
     * @param vehicule
     * @param code
     * @see RushHour
     */
    public void deplacementVehicule(Vehicule vehicule, KeyCode code) {
        if (vehicule == vehiculeSelectionee) {
            int dep = switch (code) {
                case UP -> vehicule.getDirection() == EnumDirection.V ? -1 : 0;
                case DOWN -> vehicule.getDirection() == EnumDirection.V ? 1 : 0;
                case LEFT -> vehicule.getDirection() == EnumDirection.H ? -1 : 0;
                case RIGHT -> vehicule.getDirection() == EnumDirection.H ? 1 : 0;
                default -> 0;
            };

            if (rushHour.deplacementVehicule(vehicule, dep)) {
                nbCoups++;
                coups.setText(String.valueOf(nbCoups));
                rushHour.reloadVehicule();
                animer(vehicule, dep); //Peut être retiré si on ne veut pas d'animation
                if (rushHour.winCheck()) {
                    Platform.runLater(this::gestionVictoire);
                }
            }


        }
    }

    /**
     * Anime le déplacement du véhicule.
     * <p>
     * La fonction est utilisée en prennant compte que la grille et la position du véhicule a déjà été modifié.
     * À partir de la grille rafraichi, on recule l'ImageView de 45 pixels (soit la longueur d'une cellule GridPane). Ce
     * recul représente la position initiale du véhicule. Avec Timeline, fait avancer le véhicule jusqu'à sa position
     * finale.
     *
     * @param vehicule
     * @param dep
     */
    public void animer(Vehicule vehicule, int dep) {
        if (vehicule.getDirection() == EnumDirection.H) {
            vehicule.getImageView().setTranslateX(-(45 * dep));
            TranslateTransition tt = new TranslateTransition(Duration.millis(150), vehicule.getImageView());

            gridPane.getChildren().clear();

            tt.setToX(0);
            tt.setToY(0);
            tt.play();

        } else {
            vehicule.getImageView().setTranslateY(-(45 * dep));
            TranslateTransition tt = new TranslateTransition(Duration.millis(150), vehicule.getImageView());

            gridPane.getChildren().clear();

            tt.setToX(0);
            tt.setToY(0);
            tt.play();
        }

        ArrayList<Vehicule> listeVehicule = rushHour.getListeVehicule();
        for (Vehicule i : listeVehicule) {
            if (i.getDirection() == EnumDirection.H) {
                gridPane.add(i.getImageView(), i.getPosX(), i.getPosY(), i.getLongueur(), 1);
            } else if (i.getDirection() == EnumDirection.V) {
                gridPane.add(i.getImageView(), i.getPosX(), i.getPosY(), 1, i.getLongueur());
            }
        }
    }

    /**
     * Réinitialise le niveau
     * <p>
     * Efface grilleJeu, arrête le lblChrono, réinitialise nbCoups et le chronomètre et appelle loadJeu avec la même difficulté.
     */
    @FXML
    public void resetJeu() {
        gridPane.getChildren().clear();
        for (int[] ligne : rushHour.getGrilleJeu()) {
            Arrays.fill(ligne, 0);
        }
        threadChrono.interrupt();
        nbCoups = 0;
        temps = 0;
        coups.setText(String.valueOf(nbCoups));
        lblChrono.setText("00:00");
        loadJeu(difficulte);
    }

    /**
     * Gestion du Chronomètre avec un Thread.
     */
    public void gestionTemps() {
        try {
            while (true) {
                Thread.sleep(1000);
                Platform.runLater(() -> {
                    temps++;
                    lblChrono.setText(String.format("%02d:%02d", temps / 60 % 60, temps % 60));
                });
            }

        } catch (InterruptedException e) {
        }
    }

    /**
     * Gestion de la victoire.
     * <p>
     * Arrête le Thread du chronomètre et affiche une fenêtre d'alerte montrant un message de victoire et des options pour quitter le jeu ou revenir au menu principal.
     */

    public void gestionVictoire() {
        threadChrono.interrupt();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Victoire");
        alert.setHeaderText("Partie terminée!");
        alert.setContentText("Vous avez terminée le niveau " + difficulte + " en " + nbCoups + " coups. Vous avez pris " + String.format("%02dm%02ds", temps / 60 % 60, temps % 60) + ".");
        alert.getButtonTypes().clear();
        alert.getButtonTypes().addAll(ButtonType.CLOSE, new ButtonType("Retour au menu principal"));
        InputStream resourceAsStream = getClass().getResourceAsStream("images/award.gif");
        assert resourceAsStream != null;
        alert.setGraphic(new ImageView(new Image(resourceAsStream)));

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.CLOSE) { // Ferme le jeu.
            System.exit(0);
        } else {
            retourMenuPrincipal();
        }
    }

    /**
     * Récupère le fichier FXML du menu principal, l'affiche à l'utilisateur et ferme le menu de jeu.
     */
    @FXML
    public void retourMenuPrincipal() {
        threadChrono.interrupt();

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("menuPrincipal.fxml"));
        ControllerMenuPrincipal controller;

        Scene scene;
        Stage menuStage = (Stage) retour.getScene().getWindow();

        try {
            scene = new Scene(fxmlLoader.load());
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }

        controller = fxmlLoader.getController();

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


}
