package com.group.educationalApp.games.numberEstimation;

import java.util.Random;

//Holds the game state for the Number Estimation activity:
//the target number the student must find, and the current
//position of the draggable ball on the 0-100 number line.

public class estimationGame {

    private static final int MIN_VALUE = 0;
    private static final int MAX_VALUE = 100;
    private static final int STEP = 1;

    private int targetNumber;
    private int ballPosition;
    private int score;

    public estimationGame() {
        Random random = new Random();
        this.targetNumber = random.nextInt(MAX_VALUE + 1);
        this.ballPosition = MAX_VALUE / 2;
        this.score = 0;
    }

    public int getTargetNumber() {
        return targetNumber;
    }

    public int getBallPosition() {
        return ballPosition;
    }

    public int getScore() {
        return score;
    }

    //Moves the ball left/right by one step, clamped to [0, 100]. 
    public void moveBall(int direction) {
        int next = ballPosition + (direction * STEP);
        if (next < MIN_VALUE) next = MIN_VALUE;
        if (next > MAX_VALUE) next = MAX_VALUE;
        ballPosition = next;
    }

    //Returns true if the ball is exactly on the target number.
    public boolean checkAnswer() {
        boolean correct = ballPosition == targetNumber;
        if (correct) score++;
        return correct;
    }
}
