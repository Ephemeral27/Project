package com.group.educationalApp.games.numberEstimation;

import java.util.Random;

/**
 * Holds the game logic for the Number Estimation activity: picks a
 * random target number, tracks the ball's position on a 0-100 line,
 * and checks whether the student's final position is correct.
 */
public class estimationGame {

    private int targetNumber;
    private int ballPosition;

    private static final int MIN_VALUE = 0;
    private static final int MAX_VALUE = 100;
    private static final int START_POSITION = 50;

    /**
     * Creates a new game with a random target number and the ball
     * starting at the middle of the number line.
     */
    public estimationGame() {
        Random random = new Random();
        this.targetNumber = random.nextInt(MAX_VALUE - MIN_VALUE + 1) + MIN_VALUE;
        this.ballPosition = START_POSITION;
    }

    /**
     * Returns the number the student is trying to reach.
     *
     * @return the target number
     */
    public int getTargetNumber() {
        return targetNumber;
    }

    /**
     * Returns the ball's current position on the number line (0-100).
     *
     * @return the ball's current position
     */
    public int getBallPosition() {
        return ballPosition;
    }

    /**
     * Moves the ball by the given amount, keeping it within the 0-100 range.
     *
     * @param amount how far to move the ball (negative = left, positive = right)
     */
    public void moveBall(int amount) {
        ballPosition = Math.max(MIN_VALUE, Math.min(MAX_VALUE, ballPosition + amount));
    }

    /**
     * Checks whether the ball's current position matches the target number.
     *
     * @return true if the ball is on the target number, false otherwise
     */
    public boolean checkAnswer() {
        return ballPosition == targetNumber;
    }
}
