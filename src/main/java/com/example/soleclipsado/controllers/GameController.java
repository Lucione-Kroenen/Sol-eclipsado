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

/**
 * Controlador principal de la vista del juego.
 * Gestionar la interaccion entre el usuario (JavaFX) y la logica (Modelo).
 * Controlar la actualizacion de la interfaz, manejo de eventos y flujo de la partida.
 * @author Salomon Jimenez
 * @version 1.0
 */
public class GameController {
    /** Etiqueta que muestra la palabra en guiones bajos y letras adivinadas. */
    @FXML private Label wordLabel;
    /** Campo de texto donde el usuario registra letras. */
    @FXML private TextField letterInput;
    /** Contenedor de la imagen del eclipse solar. */
    @FXML private ImageView eclipseImageView;

    /** Instacia del modelo del juego. */
    private Game game;
    /** Interfaz para las ventanas emergentes (Alerts) */
    private final IAlertBox alertBox = new AlertBox();

    /**
     * Inicializa una nueva instancia del juego con las palabras proporcionadas.
     * Punto de entrada para WelcomeController.
     * @param words Lista de palabras para iniciar la partida.
     */
    public void setWords(ArrayList<String> words) {
        this.game = new Game(words);
        updateUI();
    }

    /**
     * Maneja el evento del envio de la letra registrada por el usuario.
     * Validar que la entrada sea una univa letra entre la A y la Z, procesa un turno por letra.
     * Verificar el estado final de la partida.
     * @param event Evento de accion disparado por el boton o la tecla Enter.
     */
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

    /**
     * Sincroniza la Vista con el estado actual del Modelo.
     * Actualizar el texto de la palabra y cargar la etapa del Eclipse
     * segun los errores cometidos (etapas).
     */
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

    /**
     * Evaluar si se cumplieron las condiciones para ganar o para perder.
     * Mostrar una ventana emergente correspondiente al resultado.
     */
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

    /**
     * Gestiona la solicitud de la pista para la palabra.
     * Solicita al modelo y actualiza la interfaz si el
     * jugador aun tiene "pistas" disponibles.
     * @param event Evento de accion disparado por el boton de pistas.
     */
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
