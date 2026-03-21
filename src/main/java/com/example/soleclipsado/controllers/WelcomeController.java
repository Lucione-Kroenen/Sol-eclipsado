package com.example.soleclipsado.controllers;

import com.example.soleclipsado.models.AlertBox;
import com.example.soleclipsado.models.Game;
import com.example.soleclipsado.models.IAlertBox;
import com.example.soleclipsado.views.GameView;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.util.ArrayList;

public class WelcomeController {

    @FXML private TextField registerWord;
    @FXML private ListView<String> registerWords;

    private ObservableList<String> wordsList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        registerWords.setItems(wordsList);
    }

    @FXML
    void onAddWord() {
        String newWord = registerWord.getText().trim().toUpperCase();
        int length = newWord.length();

        if (newWord.isEmpty()) {
            alertBox.showAlertBox(
                    "Error",
                    "Campo vacio",
                    "Escribe una palabra."
            );
        } else if (length < 6 || length > 12) {
            alertBox.showAlertBox(
                    "Palabra no valida",
                    "Longitud incorrecta",
                    "La palabra debe contener entre 6 y 12 caracteres. (Ingresaste: " + length + ")"
            );
        } else if (wordsList.contains(newWord)) {
            alertBox.showAlertBox(
                    "Error",
                    "Palabra repetida",
                    "Esa palabra ya esta registrada. Intenta de nuevo."
            );
        } else if (!newWord.matches("[A-Z]+")) {
            alertBox.showAlertBox(
                    "Error",
                    "Caracteres no permitidos",
                    "La palabra solo puede contener letras del abecedario."
            );
        } else {
            wordsList.add(newWord);
            registerWord.clear();
        }
    }

    @FXML
    void onDeleteWord() {
        String selected = registerWords.getSelectionModel().getSelectedItem();
        if (selected != null) {
            wordsList.remove(selected);
        }
    }

    private final IAlertBox alertBox = new AlertBox();

    @FXML
    void onStartGame(ActionEvent event){
            if (wordsList.isEmpty()){
                alertBox.showAlertBox(
                        "Error de inicio",
                        "",
                        "Debes agregar al menos una palabra.");
                return;
            }

        try {
            GameView gameView = GameView.getInstance();
            GameController gameController = gameView.getController();
            ArrayList<String> wordsForGame = new ArrayList<>(wordsList);
            gameController.setWords(wordsForGame);
            registerWord.getScene().getWindow().hide();
            gameView.show();


        } catch (IOException e) {
            alertBox.showAlertBox(
                    "Error fatal!",
                    "No se puede cargar la vista.",
                    e.getMessage());
        }
    }


}
