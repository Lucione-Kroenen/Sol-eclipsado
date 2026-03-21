package com.example.soleclipsado.models;

import java.util.ArrayList;

/**
 * Clase principal de Sol Eclipsado
 * Coordina la interaccion entre la palabra misteriosa y el estado del Eclipse
 * @author Salomon Jimenez Arias
 * @version 1.0
 */
public class Game {

    /** Instancia encargada de la logica de la palabra oculta. */
    private MisteryWord misteryWord;
    /** Instancia encarga del contador de errores que se muestran en etapas del Eclipse. */
    private SolEclipsado solEclipsado;
    /** Contador de pistas utlizadas en la partida actual */
    private int hintsUsed = 0;
    /** Limite maximo de pistas permitidas por sesion de juego. */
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
     * Si la letra no es la correcta, el Eclipse avanzara.
     * @param letter La letra ingresada desde la interfaz.
     * @return {@code true} si la letra pertenece a la palabra, {@code false} si es un fallo.
     */
    public boolean playTurn(char letter) {
        boolean isHit = misteryWord.checkLetter(letter);
        if (!isHit) {
            solEclipsado.advance();
        }
        return isHit;
    }

    /**
     * @return El nivel actual del Eclipse(para actualizar las imagenes de la etapa).
     */
    public int getEclipseLevel() {
        return solEclipsado.getCurrentLevel();
    }

    /**
     * Obtiene la representacion de la palabra en la interfaz.
     * @return Cadena formada con guiones bajos " _ " y las letras adivinadas.
     */
    public String getDisplayWord() {
        return misteryWord.getDisplayString();
    }

    /**
     * Indicar si el juego ha termando, por medio de las etapas del Eclipse.
     * @return {@code true} Si el eclipse es total, {@code false} caso contrario.
     */
    public boolean isFullEclipse() {
        return solEclipsado.isFullEclipse() || misteryWord.isWordComplete();
    }

    /**
     * Indica si el juego finalizo por adivinar la palabra oculta.
     * @return {@code true} si la palabra ha sido descubierta.
     */
    public boolean isWordComplete() {
        return misteryWord.isWordComplete();
    }

    /**
     * @return Obtener la palabra secreta original para mostrarla en la solucion final.
     */
    public String getSecretWord() {
        return misteryWord.getSecret();
    }

    /**
     * Revela una letra de la palabra oculta.
     * Consume una unidad del contado de pistas SI el limite no ha sido alcanzado.
     * @return {@code true} si se dio una pista. {@code false} si se agotaron las pitas.
     */
    public boolean getHint() {
        if (hintsUsed < MAX_HINTS && !misteryWord.isWordComplete()) {
            misteryWord.revealRandomLetter();
            hintsUsed++;
            return true;
        }

        return false;
    }

    /**
     * @return Cantidad de pistas disponibles.
     */
    public int getRemainingHints() {
        return MAX_HINTS - hintsUsed;
    }

}