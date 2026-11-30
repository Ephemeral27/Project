package com.group.educationalApp.games.numberRecognition;

public enum Difficulty {

    EASY(3),
    MEDIUM(6),
    HARD(9);

    private final int maxValue;

    Difficulty(int maxValue) {
        this.maxValue = maxValue;
    }

    public int getMaxValue() {
        return maxValue;
    }
}
