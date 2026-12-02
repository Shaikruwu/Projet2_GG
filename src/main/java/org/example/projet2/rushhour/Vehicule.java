package org.example.projet2.rushhour;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.InputStream;

/**
 * Classe Vehicule
 * <p>
 * Représente un véhicule. Contient la couleur, sa longueur (2 = auto, 3 = camion), ses coordonnées dans la grille de jeu et son direction, ainsi que leurs getters et setters.
 *
 * @author James Tran
 * @version 1.0
 * @see RushHour
 * @since 2026
 */

public class Vehicule {
    String couleur;
    int longueur;
    int posX;
    int posY;
    EnumDirection direction;
    ImageView imageView;

    /**
     * Constructeur Vehicule
     * <p>
     * Avec les données en paramètre, construit l'adresse pour récupérer l'ImageView correspondant.
     * La taille de l'ImageView est aussi ajusté pour qu'il suit les dimensions de la grille de jeu.
     *
     * @param couleur
     * @param longueur
     * @param posX
     * @param posY
     * @param direction
     */
    public Vehicule(String couleur, int longueur, int posX, int posY, EnumDirection direction) {
        this.couleur = couleur;
        this.longueur = longueur;
        this.posX = posX;
        this.posY = posY;
        this.direction = direction;

        // Récupère l'ImageView.
        String type = ((longueur == 2) ? "auto_" : "camion_");
        InputStream resourceAsStream = getClass().getResourceAsStream("images/" + type + direction.getDirection() + "_" + getCouleur() + ".gif");
        assert resourceAsStream != null;
        Image image = new Image(resourceAsStream);

        // Taille de ImageView ajusté
        if (direction == EnumDirection.H) {
            this.imageView = new ImageView(image);
            this.imageView.setFitWidth(45 * longueur);
            this.imageView.setFitHeight(45);
        } else {
            this.imageView = new ImageView(image);
            this.imageView.setFitWidth(45);
            this.imageView.setFitHeight(45 * longueur);
        }
    }

    /**
     * Retourne la couleur du véhicule
     *
     * @return La couleur du véhicule
     */
    public String getCouleur() {
        return couleur;
    }

    /**
     * Retourne la longueur du véhicule
     *
     * @return La longueur du véhicule
     */
    public int getLongueur() {
        return longueur;
    }

    /**
     * Retourne la position horizontale de la tête du véhicule
     *
     * @return la position horizontale de la tête du véhicule
     */
    public int getPosX() {
        return posX;
    }

    /**
     * Initialise et définit la position horizontale du véhicule.
     *
     * @param posX
     */
    public void setPosX(int posX) {
        this.posX = posX;
    }

    /**
     * Retourne la position verticale de la tête du véhicule
     *
     * @return la position verticale de la tête du véhicule
     */

    public int getPosY() {
        return posY;
    }

    /**
     * Initialise et définit la position verticale du véhicule.
     *
     * @param posY
     */
    public void setPosY(int posY) {
        this.posY = posY;
    }

    /**
     * Retourne l'direction du véhicule.
     *
     * @return l'direction du véhicule
     * @see EnumDirection
     */
    public EnumDirection getDirection() {
        return direction;
    }

    /**
     * Retourne l'image du véhicule
     *
     * @return l'image du véhicule en format ImageView.
     */
    public ImageView getImageView() {
        return imageView;
    }

}
