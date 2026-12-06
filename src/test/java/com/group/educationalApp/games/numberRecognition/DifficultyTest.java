package com.group.educationalApp.games.numberRecognition;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DifficultyTest {

    @Test
    void easyShouldHaveMaxValueOf3() {
        assertEquals(3, Difficulty.EASY.getMaxValue());
    }

    @Test
    void mediumShouldHaveMaxValueOf6() {
        assertEquals(6, Difficulty.MEDIUM.getMaxValue());
    }

    @Test
    void hardShouldHaveMaxValueOf9() {
        assertEquals(9, Difficulty.HARD.getMaxValue());
    }

    @Test
    void difficultyShouldContainExactlyThreeLevels() {
        assertEquals(3, Difficulty.values().length);
    }
}