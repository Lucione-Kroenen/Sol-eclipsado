package com.example.soleclipsado.models;

import java.util.Random;
import java.util.ArrayList;

/**
 * Clase encargada de gestionar la logica de la palabra oculta.
 * Emplear una seleccion aleatoria, validacion de letras y sistema de pistas.
 * @author Salomon Jimenez
 * @version 1.0
 */
public class MisteryWord {
    /**Palabra secreta elegida para jugar la partida. */
    private String secret;
    /** Arreglo de caracteres que representa visualmente las letras que se han adivinado.*/
    private char[] displayWord;

    /**
     * Constructor de la clase.
     * Seleccionar una palabra al azar de la lista del WelcomeView.
     * Inicializa el arreglo visual con guiones " _ ".
     * @param customWords Lista de palabras (Strings) de donde se escoge la palabra secreta.
     * */
    public MisteryWord(ArrayList<String> customWords) {
        Random random = new Random();
        int index = random.nextInt(customWords.size());
        this.secret = customWords.get(index).toUpperCase();

        this.displayWord = new char[secret.length()];
        for (int i = 0; i < displayWord.length; i++) {
            displayWord[i] = '_';
        }
    }

    /**
     * "Normaliza" caracteres especiales como vocales con la tilde.
     * Las vocales con tilde las convierten en vocales base mayus.
     * @param c Caracter a normalizar.
     * @return Caracter normalizado en mayus.
     */
    private char normalize(char c) {
        return switch (Character.toUpperCase(c)){
            case 'Á' -> 'A';
            case 'É' -> 'E';
            case 'Í' -> 'I';
            case 'Ó' -> 'O';
            case 'Ú' -> 'U';
            default -> Character.toUpperCase(c);
        };
    }

    /**
     * Verificar si la letra que digita el jugador pertenece a la palabra secreta.
     * Actualiza {@code displayWord} si hay coincidencia.
     * @param letter Letra a comprobar.
     * @return {@code true} Si la letra fue encontrada, {@code false} en caso contrario.
     */
    public boolean checkLetter(char letter) {
        boolean found = false;
        char userLetterNormalized = normalize(letter);

        for (int i = 0; i < secret.length(); i++) {
            if (normalize(secret.charAt(i)) == userLetterNormalized) {
                displayWord[i] = secret.charAt(i);
                found = true;
            }
        }
        return found;
    }

    /**
     * Sistema de pistas: Identificar las letras que no se han revelado.
     * Las letras se revelan de manera aleatoria.
     */
    public void revealRandomLetter() {
        ArrayList<Integer> hiddenIndices = new ArrayList<>();

        for (int i = 0; i < displayWord.length; i++) {
            if (displayWord[i] == '_') {
                hiddenIndices.add(i);
            }
        }

        if (!hiddenIndices.isEmpty()) {
            Random random = new Random();
            int randomIndex = hiddenIndices.get(random.nextInt(hiddenIndices.size()));

            char letterToReveal = secret.charAt(randomIndex);

            checkLetter(letterToReveal);
        }

    }

    /**
     * Genera una representacion visual de la palabra con espacios entre caracteres.
     * @return String con formato "A _ C _ _ _".
     */
    public String getDisplayString() {
        StringBuilder sb = new StringBuilder();
        for (char c : displayWord) {
            sb.append(c).append(" ");
        }

        return  sb.toString().trim();
    }

    /**
     * Comprueba si el jugador ha revelado todas las letras de la palabra.
     * @return {@code true} si no quedan guiones bajos, {@code false} si falta alguna letra.
     */
    public boolean isWordComplete() {
        for (char c : displayWord) {
            if (c == '_') return false;
        }

        return true;
    }

    /**
     * @return La palabra secreta completa.
     */
    public String getSecret(){
        return secret;
    }

}

