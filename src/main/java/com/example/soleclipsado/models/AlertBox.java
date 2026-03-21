package com.example.soleclipsado.models;

import javafx.scene.control.Alert;

public class AlertBox implements IAlertBox {

    @Override
    public void showAlertBox(String title, String header, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
