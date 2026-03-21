package com.example.soleclipsado.models;

/**
 * Clase encargada de gestionar el estado del "Eclipse solar".
 * Actua como contador de errores del jugador, controla la progresion
 * con base a las etapas del sol antes del eclipse total.
 * @author Salomon Jimenez
 * @version 1.0
 */

public class SolEclipsado {
    /** Nivel actual del eclipse (0 - 5). */
    private int currentLevel;
    /** Nivel maximo del eclipse total. */
    private final int MAX_LEVEL = 5;

    /**
     * Constructor de la clase. Inicializa el eclipse en el nivel 0.
     */
    public SolEclipsado() {
        this.currentLevel = 0;
    }

    /**
     * Incrementa el nivel del eclips de 1 en 1.
     * Se llama cada vez que el jugador comete un error en la partida.
     */
    public void advance() {
        if (currentLevel < MAX_LEVEL) {
            currentLevel++;
        }
    }

    /**
     * Obtiene el nivel actual del eclipse.
     * Este valor se usa para cargar la imagen correspondiente (etapaX.jpg).
     * @return El nivel actual del eclipse entre 0 y 5.
     */
    public int getCurrentLevel() {
        return currentLevel;
    }

    /**
     * Verifica si se alcanzo el eclipse total.
     * @return {@code true} si el nivel actual es igual o mayor al maximo,
     * {@code false} en caso contrario.
     */
    public boolean isFullEclipse() {
        return currentLevel >= MAX_LEVEL;
    }

    /**
     * Reinicia el estado del eclipse al nivel inicial.
     */
    public void reset() {
        this.currentLevel = 0;
    }
}
