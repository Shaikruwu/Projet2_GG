package org.example.projet2.matrice;

import javafx.fxml.FXML;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;

/**
 * Controller JavaFX ControllerMatrice.
 * <p>
 * Associe tout les éléments de l'interface et crée les matrices.
 *
 * @author James Tran
 * @version 1.0
 * @since 2026
 */
public class ControllerMatrice {

    TextField[][] tabText1 = new TextField[13][13];
    TextField[][] tabText2 = new TextField[13][13];

    Matrice matrice1 = new Matrice(3, 3);
    Matrice matrice2 = new Matrice(3, 3);
    Matrice matriceR = null;

    int mode = 0;

    @FXML
    RadioButton radioButtonAdd;
    @FXML
    RadioButton radioButtonSous;
    @FXML
    RadioButton radioButtonMulti;
    @FXML
    ToggleGroup toggleGroup;

    @FXML GridPane pane1;
    @FXML GridPane pane2;
    @FXML GridPane paneR;

    @FXML Spinner<Integer> spinnerLigne1;
    @FXML Spinner<Integer> spinnerColonne1;
    @FXML Spinner<Integer> spinnerLigne2;
    @FXML Spinner<Integer> spinnerColonne2;

    @FXML
    Button boutonCalc;
    @FXML Button boutonEff;

    @FXML
    Text textSymbol;
    @FXML
    Text textError;

    /**
     * Génère les grilles de TextField de la matrice 1 et 2, intéragissable par l'utilisateur.
     * @param tabText
     * @param pane
     * @param matrice
     */
    public void buildGrid(TextField[][] tabText, GridPane pane, Matrice matrice){
        pane.getChildren().clear();
        pane.getColumnConstraints().clear();
        pane.getRowConstraints().clear();

        for (int i = 0; i < matrice.getNbLigne(); i++){
            for(int j = 0; j < matrice.getNbColonne(); j++){
                TextField textField = new TextField();
                textField.setMaxWidth(50);
                textField.setPrefHeight(50);
                textField.setAlignment(Pos.CENTER);
                GridPane.setHalignment(textField, HPos.CENTER);
                GridPane.setValignment(textField, VPos.CENTER);
                tabText[i][j] = textField;
                pane.add(textField, j, i);
            }
        }
    }

    /**
     * Génère les grilles de TextField de la matrice résultante, non intéragissable par l'utilisateur.
     * @param matriceR
     * @param pane
     */
    public void buildGridR(Matrice matriceR, GridPane pane){
        pane.getChildren().clear();
        pane.getColumnConstraints().clear();
        pane.getRowConstraints().clear();

        for (int i = 0; i < matriceR.getNbLigne(); i++){
            for(int j = 0; j < matriceR.getNbColonne(); j++){
                TextField textField = new TextField();
                textField.setMaxWidth(50);
                textField.setPrefHeight(50);
                textField.setAlignment(Pos.CENTER);
                GridPane.setHalignment(textField, HPos.CENTER);
                GridPane.setValignment(textField, VPos.CENTER);
                textField.setEditable(false);
                textField.setText(""+matriceR.getMatrice()[i][j]);
                pane.add(textField, j, i);
            }
        }
    }

    /**
     * Convertit les grilles de TextField en matrice, appelle la fonction de calcul selectionné par l'utilisateur
     * (addition, soustraction, multiplication), et affiche le résultat avec buildGridR.
     */
    @FXML
    public void prepCalcul(){
        for(int i = 0; i < matrice1.getNbLigne(); i++){ //Conversion matrice 1
            for (int j = 0; j < matrice1.getNbColonne(); j++){
                try{
                    matrice1.getMatrice()[i][j] = Double.parseDouble(tabText1[i][j].getText());
                } catch (Exception e) {
                    textError.setText("Erreur: Une des valeurs est invalide ou non insérée.");
                    throw new RuntimeException(e);
                }
            }
        }

        for(int i = 0; i < matrice2.getNbLigne(); i++){ //Conversion matrice 2
            for (int j = 0; j < matrice2.getNbColonne(); j++){
                try{
                    matrice2.getMatrice()[i][j] = Double.parseDouble(tabText2[i][j].getText());
                } catch (Exception e) {
                    textError.setText("Erreur: Une des valeurs est invalide ou non insérée.");
                    throw new RuntimeException(e);
                }
            }
        }


        switch (mode) {
            case 0: // Addition
                matriceR = matrice1.additionner(matrice2);
                break;
            case 1: //Soustraction
                matriceR = matrice1.soustraire(matrice2);
                break;
            case 2: //Multiplication, gérée dans un thread.
                Thread thread = new Thread(() -> matriceR = matrice1.multiplier(matrice2));
                thread.setDaemon(true);
                thread.start();
                try {
                    thread.join();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
        }

        // Génère le résultat
        for(int i = 0; i < matriceR.getNbLigne(); i++){
            for(int j = 0; j<matriceR.getNbColonne(); j++){
                buildGridR(matriceR, paneR);
            }
        }

    }

    /**
     * Efface les valeurs insérées dans les TextFields et efface la matrice résultante de l'interface.
     */
    @FXML
    public void effacer(){
        buildGrid(tabText1, pane1, matrice1);
        buildGrid(tabText2, pane2, matrice2);
        paneR.getChildren().clear();
        paneR.getColumnConstraints().clear();
        paneR.getRowConstraints().clear();
    }

    /**
     * Vérifie si les matrices sont valides avant de calculer. Si'il ne sont pas valide, le bouton « calculer » est
     * bloquée et un message d'erreur est affiché.
     */
    public void check(){
        if(matrice1.getNbLigne() == matrice2.getNbLigne() && matrice1.getNbColonne() == matrice2.getNbColonne() && mode != 2){
            boutonCalc.setDisable(false);
            textError.setVisible(false);
        } else if ((matrice1.getNbColonne() == matrice2.getNbLigne() && mode == 2)) {
            boutonCalc.setDisable(false);
            textError.setVisible(false);
        } else {
            boutonCalc.setDisable(true);
            textError.setVisible(true);
            paneR.getChildren().clear();
            paneR.getColumnConstraints().clear();
            paneR.getRowConstraints().clear();
            paneR.add(textError, 0,0);
            textError.setText("Erreur: Dimensions invalides");
        }
    }

    /**
     * Change le mode de calcul selon le RadioButton selectionné.
     */
    public void modeSwitch(){
        if(radioButtonAdd.isSelected()){
            mode = 0;
            textSymbol.setText("+");
            check();
        } else if (radioButtonSous.isSelected()){
            mode = 1;
            textSymbol.setText("-");
            check();
        } else if (radioButtonMulti.isSelected()){
            mode = 2;
            textSymbol.setText("x");
            check();
        }
    }

    /**
     * Initialise les spinners et construit les matrices initiales 1 et 2.
     */
    @FXML
    public void initialize(){

        spinnerLigne1.valueProperty().addListener((e, oldVal, newVal) -> {
            matrice1.setNbLigne(newVal);
            matrice1 = new Matrice(matrice1.getNbLigne(), matrice1.getNbColonne());
            buildGrid(tabText1, pane1, matrice1);
            check();
        });
        spinnerColonne1.valueProperty().addListener((e, oldVal, newVal) -> {
            matrice1.setNbColonne(newVal);
            matrice1 = new Matrice(matrice1.getNbLigne(), matrice1.getNbColonne());
            buildGrid(tabText1, pane1, matrice1);
            check();
        });
        spinnerLigne2.valueProperty().addListener((e, oldVal, newVal) -> {
            matrice2.setNbLigne(newVal);
            matrice2 = new Matrice(matrice2.getNbLigne(), matrice2.getNbColonne());
            buildGrid(tabText2, pane2, matrice2);
            check();
        });
        spinnerColonne2.valueProperty().addListener((e, oldVal, newVal) -> {
            matrice2.setNbColonne(newVal);
            matrice2 = new Matrice(matrice2.getNbLigne(), matrice2.getNbColonne());
            buildGrid(tabText2, pane2, matrice2);
            check();
        });

        buildGrid(tabText1, pane1, matrice1);
        buildGrid(tabText2, pane2, matrice2);
    }


}
