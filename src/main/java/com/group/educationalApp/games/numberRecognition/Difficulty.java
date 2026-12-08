package com.group.educationalApp.games.numberRecognition;

/**
 * Difficulty levels for the dice activity. Each level sets the highest
 * number a die can show.
 */
public enum Difficulty {

    /** Dice show numbers from 1 to 3. */
    EASY(3),

    /** Dice show numbers from 1 to 6. */
    MEDIUM(6),

    /** Dice show numbers from 1 to 9. */
    HARD(9);

    /** The highest number a die can show at this difficulty. */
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