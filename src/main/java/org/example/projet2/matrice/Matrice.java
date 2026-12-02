package org.example.projet2.matrice;

/**
 * Représente une matrice composée de nbLigne de ligne et nbColonne de colonne
 *
 * La classe possède les fonctions pour additionner, soustraire et multiplier une autre matrice avec soi même.
 * La vérification est faites dans le controller de l'application. Ceci informe l'utilisateur si sa configuraison est
 * valide directement et évite des erreurs dans les fonctions de cette classe.
 * @author James Tran
 * @version 1.0
 * @since 2026
 * @see ControllerMatrice
 */
public class Matrice {

    private double[][] matrice;
    private int nbLigne;
    private int nbColonne;

    /**
     * Constructeur de Matrice.
     * Fait une matrice à partir du nombre de ligne et de colonne fourni en paramètre.
     * @param nbLigne
     * @param nbColonne
     */
    public Matrice(int nbLigne, int nbColonne) {
        this.nbLigne = nbLigne;
        this.nbColonne = nbColonne;
        this.matrice = new double[nbLigne][nbColonne];
    }

    /**
     * Retourne la matrice en format double[][]
     * @return La matrice
     */
    public double[][] getMatrice() {
        return matrice;
    }

    /**
     * Retourne le nombre de ligne que possède la matrice en int
     * @return Nombre de ligne dans la matrice
     */
    public int getNbLigne() {
        return nbLigne;
    }

    /**
     * Définit le nombre de ligne et l'attribut à la matrice.
     * @param nbLigne
     */
    public void setNbLigne(int nbLigne) {
        this.nbLigne = nbLigne;
    }
    /**
     * Retourne le nombre de colonne que possède la matrice en int
     * @return Nombre de colonne dans la matrice
     */
    public int getNbColonne() {
        return nbColonne;
    }

    /**
     * Définit le nombre de colonne et l'attribut à la matrice.
     * @param nbColonne
     */
    public void setNbColonne(int nbColonne) {
        this.nbColonne = nbColonne;
    }

    /**
     * Additionne la matrice avec une autre matrice de même dimension.
     *
     * Additionne chaque cellule avec sa cellule respective et insère le resultat dans la matrice resultant.
     * @param matrice2
     * @return La matrice résultant
     */
    public Matrice additionner(Matrice matrice2){
        Matrice matriceR = new Matrice(nbLigne, nbColonne);
        for (int i = 0; i < nbLigne; i++) {
            for (int j = 0; j < nbColonne; j++) {
                matriceR.getMatrice()[i][j] = matrice[i][j] + matrice2.getMatrice()[i][j];
            }
        }
        return matriceR;
    }
    /**
     * Soustrait la matrice avec une autre matrice de même dimension.
     *
     * Soustrait chaque cellule avec sa cellule respective et insère le resultat dans la matrice resultant.
     * @param matrice2
     * @return La matrice résultant
     */

    public Matrice soustraire(Matrice matrice2){
        Matrice matriceR = new Matrice(nbLigne, nbColonne);
        for (int i = 0; i < nbLigne; i++) {
            for (int j = 0; j < nbColonne; j++) {
                matriceR.getMatrice()[i][j] = matrice[i][j] - matrice2.getMatrice()[i][j];
            }
        }
        return matriceR;
    }

    /**
     * Multiplie la matrice avec une autre matrice valide (nbLigne de la matrice 1 = nbColonne de la matrice 2). Vérifiée
     * dans ControllerMatrice.
     * La matrice est calculée en défilant les valeurs de la colonne
     * @param matrice2
     * @return La matrice résultant
     */
    public Matrice multiplier(Matrice matrice2){
        Matrice matriceR = new Matrice(nbLigne, matrice2.getNbColonne());
        for (int i = 0; i < nbLigne; i++) {
            for (int j = 0; j < matrice2.getNbColonne(); j++) {
                for (int k = 0; k < matrice2.getNbLigne(); k++){
                    matriceR.getMatrice()[i][j] += matrice[i][k] * matrice2.getMatrice()[k][j];
                }
            }
        }
        return matriceR;
    }
}
