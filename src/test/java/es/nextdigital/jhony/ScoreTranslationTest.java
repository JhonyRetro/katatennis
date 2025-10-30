package es.nextdigital.jhony;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class ScoreTranslationTest {
    static Stream<TestCase> testCases() {
        return Stream.of(
                new TestCase(0, 0, "Love-Love"),
                new TestCase(0, 1, "Love-Fifteen"),
                new TestCase(0, 2, "Love-Thirty"),
                new TestCase(0, 3, "Love-Forty"),
                new TestCase(0, 4, "Game - Player Two"),
                new TestCase(1, 0, "Fifteen-Love"),
                new TestCase(1, 1, "Fifteen-Fifteen"),
                new TestCase(1, 2, "Fifteen-Thirty"),
                new TestCase(1, 3, "Fifteen-Forty"),
                new TestCase(2, 0, "Thirty-Love"),
                new TestCase(2, 1, "Thirty-Fifteen"),
                new TestCase(2, 2, "Thirty-Thirty"),
                new TestCase(2, 3, "Thirty-Forty"),
                new TestCase(3, 0, "Forty-Love"),
                new TestCase(3, 1, "Forty-Fifteen"),
                new TestCase(3, 2, "Forty-Thirty"),
                new TestCase(3, 3, "Deuce"),
                new TestCase(3, 4, "Advantage Player Two"),
                new TestCase(4, 0, "Game - Player One"),
                new TestCase(4, 3, "Advantage Player One"),
                new TestCase(4, 4, "Deuce"),
                new TestCase(5, 3, "Game - Player One"),
                new TestCase(5, 4, "Advantage Player One"),
                new TestCase(4, 5, "Advantage Player Two")
        );
    }

    @Test
    void testRoundScoringCreation() {
        RoundScoring empty = new RoundScoring();
        RoundScoring notEmpty = new RoundScoring(2, 3);
        assertAll(
                () -> assertEquals(0, empty.getPlayerOneScore()),
                () -> assertEquals(0, empty.getPlayerTwoScore()),
                () -> assertEquals(2, notEmpty.getPlayerOneScore()),
                () -> assertEquals(3, notEmpty.getPlayerTwoScore())
        );
    }

    @Test
    void testRoundScoringAttributeModification() {
        RoundScoring roundScoring = new RoundScoring(2, 3);

        roundScoring.setPlayerOneScore(5);
        roundScoring.setPlayerTwoScore(6);

        assertAll(
                () -> assertEquals(5, roundScoring.getPlayerOneScore()),
                () -> assertEquals(6, roundScoring.getPlayerTwoScore())
        );
    }

    @Test
    void translationShouldReturnNullWhenNotReceivingPositiveInteger() {
        RoundScoring roundScoring = new RoundScoring(-1, 0);

        String result = roundScoring.transformScoreToText();

        assertNull(result);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("testCases")
    void testScoreTranslation(TestCase testCase) {
        RoundScoring roundScoring = new RoundScoring(testCase.playerOneScore(), testCase.playerTwoScore());

        String result = roundScoring.transformScoreToText();

        assertEquals(testCase.expected(), result);
    }

    private record TestCase(int playerOneScore, int playerTwoScore, String expected) {
        public String toString() {
            return playerOneScore + "-" + playerTwoScore + " should return " + expected;
        }
    }
}

