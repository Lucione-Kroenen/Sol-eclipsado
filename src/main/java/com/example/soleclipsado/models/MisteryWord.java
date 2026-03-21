package com.example.soleclipsado.models;

import java.util.Random;
import java.util.ArrayList;

public class MisteryWord {
    private String secret;
    private char[] displayWord;

    //Constructor
    public MisteryWord(ArrayList<String> customWords) {
        Random random = new Random();
        int index = random.nextInt(customWords.size());
        this.secret = customWords.get(index).toUpperCase();

        this.displayWord = new char[secret.length()];
        for (int i = 0; i < displayWord.length; i++) {
            displayWord[i] = '_';
        }
    }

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

    public String getDisplayString() {
        StringBuilder sb = new StringBuilder();
        for (char c : displayWord) {
            sb.append(c).append(" ");
        }

        return  sb.toString().trim();
    }

    public boolean isWordComplete() {
        for (char c : displayWord) {
            if (c == '_') return false;
        }

        return true;
    }

    public String getSecret(){
        return secret;
    }

}

