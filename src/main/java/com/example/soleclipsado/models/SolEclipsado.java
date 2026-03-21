package com.example.soleclipsado.models;

public class SolEclipsado {

    private int currentLevel;
    private final int MAX_LEVEL = 5;

    public SolEclipsado() {
        this.currentLevel = 0;
    }

    public void advance() {
        if (currentLevel < MAX_LEVEL) {
            currentLevel++;
        }
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public boolean isFullEclipse() {
        return currentLevel >= MAX_LEVEL;
    }

    public void reset() {
        this.currentLevel = 0;
    }
}
