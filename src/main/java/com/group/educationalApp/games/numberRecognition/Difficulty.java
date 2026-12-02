package com.group.educationalApp.games.numberRecognition;

public enum Difficulty {

    EASY(3),
    MEDIUM(6),
    HARD(9);

    private final int maxValue;

    /**
     * Sets the max value corresponding to the chosen difficulty level
     * @param maxValue the given difficulty level's int max value
     */
    Difficulty(int maxValue) {
        this.maxValue = maxValue;
    }

    /**
     * Gets the max value corresponding to the chosen difficulty level
     * @return maxValue
     */
    public int getMaxValue() {
        return maxValue;
    }
}
