package org.example.projet2.rushhour;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * Classe RushHour
 * <p>
 * Représente une partie de Rush Hour. Génère la partie en affichant les véhicules dans le GridPane dans son Controller et conserve une carte des voitures dans grilleJeu.
 * Gère aussi si un véhicule peut se déplacer dans une direction désirée et vérifie si la partie a été gagnée.
 *
 * @author James Tran
 * @version 1.0
 * @see ControllerRushHour
 * @since 2026
 */
public class RushHour {
    private final ArrayList<Vehicule> listeVehicule = new ArrayList<>();
    private final int[][] grilleJeu = new int[6][6]; // [Y][X]

    /**
     * Constructeur
     * <p>
     * Génère la carte de jeu selon la difficulté en paramètre. Le fichier de donnée contient tous les données nécessaires pour un véhicule. Le constructeur fait la lecture du fichier et ajoute chaque véhicule dans listeVehicule.
     *
     * @param difficulte
     */
    public RushHour(String difficulte) {
        try {
            InputStream resourceAsStream = getClass().getResourceAsStream("donnees/" + difficulte + ".txt");
            assert resourceAsStream != null;
            try (BufferedReader br = new BufferedReader(new InputStreamReader(resourceAsStream))) { //Lecture des fichiers, liste des vehicules
                String ligne;

                while ((ligne = br.readLine()) != null && !ligne.isBlank()) {
                    String[] vehiculeValeurs = ligne.split(",");
                    listeVehicule.add(new Vehicule(vehiculeValeurs[0], Integer.parseInt(vehiculeValeurs[1]), Integer.parseInt(vehiculeValeurs[2]), Integer.parseInt(vehiculeValeurs[3]), EnumDirection.valueOf(vehiculeValeurs[4])));
                }
            }
        } catch (IOException e) {
            System.out.println(e);
        }
        ;

        // Ajout dans la grille
        for (int i = 0; i < listeVehicule.size(); i++) { //pour chaque voiture
            for (int step = 0; step < listeVehicule.get(i).getLongueur(); step++) { //
                grilleJeu[listeVehicule.get(i).getPosY() + step * listeVehicule.get(i).getDirection().getPosY()][listeVehicule.get(i).getPosX() + step * listeVehicule.get(i).getDirection().getPosX()] = i + 1;
            }
        }
    }


    /**
     * Retourne la liste de véhicule en format ArrayList<Vehicule>.
     *
     * @return La liste de véhicule en format ArrayList<Vehicule>
     */
    public ArrayList<Vehicule> getListeVehicule() {
        return listeVehicule;
    }

    /**
     * Retourne la grille de jeu
     *
     * @return La grille de jeu en format int[][]
     */
    public int[][] getGrilleJeu() {
        return grilleJeu;
    }

    /**
     * Vérifie si le véhicule en paramètre peut se déplacer dans la direction désirée en paramètre (-1 = descend en posX/posY, 1 = monte en posX/posY).
     * Si le véhicule veut se déplacer en haut ou à gauche (dep = -1), regarde directement à côté de la tête du véhicule si la cellule est vide ou n'est pas hors de la grille de jeu.
     * Si le véhicule veut se déplacer en bas ou à droite (dep = 1), regarde la cellule posVehicule + longueur pour voir si la cellule est vide ou n'est pas hors de la grille de jeu.
     *
     * @param vehicule
     * @param dep
     * @return true si le véhicule peut se déplacer, false s'il ne peut pas.
     */
    public boolean deplacementVehicule(Vehicule vehicule, int dep) {
        if (dep == 0) {
            return false;
        } else if (vehicule.direction == EnumDirection.H && dep == -1) { // Gauche
            if (vehicule.getPosX() != 0 && grilleJeu[vehicule.getPosY()][vehicule.getPosX() + dep] == 0) {
                vehicule.setPosX(vehicule.getPosX() - 1);
                return true;
            }
        } else if (vehicule.direction == EnumDirection.H && dep == 1) { // Droite
            if ((vehicule.getPosX() + vehicule.getLongueur() - 1) != 5 && grilleJeu[vehicule.getPosY()][vehicule.getPosX() + vehicule.getLongueur()] == 0) {
                vehicule.setPosX(vehicule.getPosX() + 1);
                return true;
            }
        } else if (vehicule.direction == EnumDirection.V && dep == -1) { // haut
            if (vehicule.getPosY() != 0 && grilleJeu[vehicule.getPosY() + dep][vehicule.getPosX()] == 0) {
                vehicule.setPosY(vehicule.getPosY() - 1);
                return true;
            }
        } else if (vehicule.direction == EnumDirection.V && dep == 1) { //  bas
            if ((vehicule.getPosY() + vehicule.getLongueur() - 1) != 5 && grilleJeu[vehicule.getPosY() + vehicule.getLongueur()][vehicule.getPosX()] == 0) {
                vehicule.setPosY(vehicule.getPosY() + 1);
                return true;
            }
        }
        return false;
    }

    public void reloadVehicule() {
        for (int[] ligne : grilleJeu) {
            Arrays.fill(ligne, 0);
        }

        for (int i = 0; i < listeVehicule.size(); i++) { //pour chaque voiture
            for (int step = 0; step < listeVehicule.get(i).getLongueur(); step++) { //
                grilleJeu[listeVehicule.get(i).getPosY() + step * listeVehicule.get(i).getDirection().getPosY()][listeVehicule.get(i).getPosX() + step * listeVehicule.get(i).getDirection().getPosX()] = i + 1;
            }
        }
    }

    /**
     * Vérifie si la voiture rouge est à la position (4,2) de la grille (La voiture est juste à la sortie de la grille).
     *
     * @return true si le joueur a gagné, false si la grille n'est pas résolue.
     */
    public boolean winCheck() {
        for (Vehicule i : listeVehicule) {
            if (i.getCouleur().equals("rouge") && i.getPosX() == 4 && i.getPosY() == 2) {
                return true;
            }
        }
        return false;
    }

    ;


}
