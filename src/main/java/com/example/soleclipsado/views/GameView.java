package com.example.soleclipsado.views;

import com.example.soleclipsado.controllers.GameController;
import javafx.fxml.FXMLLoader;
import java.io.IOException;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class GameView extends Stage {

    private final GameController controller;

    public GameView() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/com/example/soleclipsado/game-view.fxml"));
        Parent root = fxmlLoader.load();

        controller = fxmlLoader.getController();

        Scene scene = new Scene(root);
        setTitle("Sol eclipsado");
        setScene(scene);
        setResizable(false);
    }

    public GameController getController() {
        return controller;
    }

    public static GameView getInstance() throws IOException {
        if (GameViewHolder.INSTANCE == null) {
            GameViewHolder.INSTANCE = new GameView();
        }
        return GameViewHolder.INSTANCE;
    }

    private static class GameViewHolder {
        private static GameView INSTANCE;
    }
}
