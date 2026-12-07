package com.group.educationalApp.games.numberEstimation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the game logic behind the Number Estimation activity.
 */
public class estimationGameTest {

    private estimationGame game;

    @BeforeEach
    public void setUp() {
        game = new estimationGame();
    }

    @Test
    public void testTargetNumberIsWithinValidRange() {
        int target = game.getTargetNumber();
        assertTrue(target >= 0 && target <= 100,
                "Target number should be between 0 and 100");
    }

    @Test
    public void testBallStartsAtMiddlePosition() {
        assertEquals(50, game.getBallPosition(),
                "Ball should start at position 50");
    }

    @Test
    public void testMoveBallRightIncreasesPosition() {
        game.moveBall(5);
        assertEquals(55, game.getBallPosition());
    }

    @Test
    public void testMoveBallLeftDecreasesPosition() {
        game.moveBall(-10);
        assertEquals(40, game.getBallPosition());
    }

    @Test
    public void testBallPositionCannotExceedMaxValue() {
        game.moveBall(1000);
        assertEquals(100, game.getBallPosition(),
                "Ball should be clamped at 100");
    }

    @Test
    public void testBallPositionCannotGoBelowMinValue() {
        game.moveBall(-1000);
        assertEquals(0, game.getBallPosition(),
                "Ball should be clamped at 0");
    }

    @Test
    public void testCheckAnswerReturnsTrueWhenBallIsOnTarget() {
        int target = game.getTargetNumber();
        int amountToMove = target - game.getBallPosition();
        game.moveBall(amountToMove);
        assertTrue(game.checkAnswer(),
                "checkAnswer() should return true when the ball reaches the target");
    }

    @Test
    public void testCheckAnswerReturnsFalseWhenBallIsNotOnTarget() {
        int target = game.getTargetNumber();
        int wrongPosition = (target == 0) ? 100 : 0;
        int amountToMove = wrongPosition - game.getBallPosition();
        game.moveBall(amountToMove);
        assertFalse(game.checkAnswer(),
                "checkAnswer() should return false when the ball is not on the target");
    }
}