package com.example.soleclipsado.controllers;

import com.example.soleclipsado.models.AlertBox;
import com.example.soleclipsado.models.Game;
import com.example.soleclipsado.models.IAlertBox;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.ArrayList;


public class GameController {
    @FXML private Label wordLabel;
    @FXML private TextField letterInput;
    @FXML private ImageView eclipseImageView;

    private Game game;
    private final IAlertBox alertBox = new AlertBox();

    public void setWords(ArrayList<String> words) {
        this.game = new Game(words);
        updateUI();
    }

    @FXML
    void onSendLetter(ActionEvent event) {
        String input = letterInput.getText().trim().toUpperCase();

        if (input.isEmpty() || !input.matches("[A-Z]")) {
            alertBox.showAlertBox(
                    "Entrada invalida",
                    "",
                    "Debes ingresar una sola letra [A-Z]"
            );
            letterInput.clear();
            return;
        }

        char letter = input.charAt(0);

        boolean isHit = game.playTurn(letter);
        updateUI();
        letterInput.clear();
        checkGameStatus();

    }

    private void updateUI() {
        wordLabel.setText(game.getDisplayWord());
        int level = game.getEclipseLevel();
        String imagePath = "/com/example/soleclipsado/images.eclipse/etapa" + level + ".jpg";
        try {
            Image newImage = new Image(getClass().getResourceAsStream(imagePath));
            eclipseImageView.setImage(newImage);
        } catch (Exception e) {
            System.err.println("No se encontro imagen: " + imagePath);
        }
    }

    private void checkGameStatus() {
        if (game.isWordComplete()) {
            alertBox.showAlertBox(
                    "GANASTE!!!",
                    "",
                    "Has evitado el eclipse. La palabra era: " + game.getSecretWord()
            );
        } else if (game.isFullEclipse()) {
            alertBox.showAlertBox(
                    "JUEGO TERMINADO",
                    "El sol ha sido eclipsado...",
                    "La palabra oculta era: " + game.getSecretWord()
            );
        }
    }

    @FXML
    void onHelpRequest(ActionEvent event) {
        if (game != null && !game.isFullEclipse() && !game.isWordComplete()) {
            boolean hintGiven = game.getHint();

            if (hintGiven) {
                updateUI();

                alertBox.showAlertBox(
                        "PISTA DEL SOL",
                        "Una luz ha aparecido!",
                        "Se revelo una letra. Te quedan " + game.getRemainingHints() + " pistas."
                );

                checkGameStatus();
            } else {
                alertBox.showAlertBox(
                        "Sin energia",
                        "Pistas agotadas...",
                        "Ya no puedes pedir mas ayuda en esta partida."
                );
            }
        }
    }

}
