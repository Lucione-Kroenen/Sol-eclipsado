package com.example.soleclipsado.models;

import java.util.ArrayList;

/**
 * Clase principal de Sol Eclipsado
 * Coordina la interaccion entre la palabra misteriosa y el estado del Eclipse
 * @author Salomon Jimenez Arias
 * @version 1.0
 */

public class Game {

    private MisteryWord misteryWord;
    private SolEclipsado solEclipsado;
    private int hintsUsed = 0;
    private final int MAX_HINTS = 3;

    /**
     * Constructor de la clase. Inicializa una partida nueva
     * creando la instancia de palabra misteriosa y el eclipse.
     */
    public Game(ArrayList<String> wordsFromUser) {
        this.misteryWord = new MisteryWord(wordsFromUser);
        this.solEclipsado = new SolEclipsado();
    }

    /**
     * Procesa el intento del jugador al ingresar una letra.
     * Si la letra no existe, avanza el estado del Eclipse.
     * @param letter La letra ingresada desde la interfaz.
     * @return true Si la letra fue correcta, false Si ha fallado.
     */
    public boolean playTurn(char letter) {
        boolean isHit = misteryWord.checkLetter(letter);
        if (!isHit) {
            solEclipsado.advance();
        }
        return isHit;
    }

    public int getEclipseLevel() {
        return solEclipsado.getCurrentLevel();
    }

    /**
     * @return El estado actual de la palabra, utilizara raya al piso " _ " y las letras adivinadas.
     */
    public String getDisplayWord() {
        return misteryWord.getDisplayString();
    }

    /**
     * Indicar si el juego ha termando, por medio de la victoria o derrota.
     * @return true Si el sol se eclipso totalmente o si se adivino la palabra.
     */
    public boolean isFullEclipse() {
        return solEclipsado.isFullEclipse() || misteryWord.isWordComplete();
    }

    public boolean isWordComplete() {
        return misteryWord.isWordComplete();
    }

    public String getSecretWord() {
        return misteryWord.getSecret();
    }

    public boolean getHint() {
        if (hintsUsed < MAX_HINTS && !misteryWord.isWordComplete()) {
            misteryWord.revealRandomLetter();
            hintsUsed++;
            return true;
        }

        return false;
    }

    public int getRemaininHints() {
        return MAX_HINTS - hintsUsed;
    }

}