package es.nextdigital.jhony;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;

class GameScoringTest {
    static Stream<TestCase> testCases() {
        return Stream.of(
                new TestCase(0, 0, "0-0"),
                new TestCase(0, 2, "0-2"),
                new TestCase(6, 0, "Player One wins the set"),
                new TestCase(0, 6, "Player Two wins the set"),
                new TestCase(6, 4, "Player One wins the set"),
                new TestCase(6, 5, "6-5"),
                new TestCase(5, 6, "5-6"),
                new TestCase(7, 5, "Player One wins the set"),
                new TestCase(5, 7, "Player Two wins the set"),
                new TestCase(6, 6, "Tiebreak"),
                new TestCase(7, 6, "Player One wins the set"),
                new TestCase(6, 7, "Player Two wins the set"),
                new TestCase(8, 6, "Player One wins the set")
        );
    }

    @Test
    void testGameScoringCreation() {
        GameScoring empty = new GameScoring();
        GameScoring notEmpty = new GameScoring(2, 3);
        assertAll(
                () -> assertEquals(0, empty.getPlayerOneGames()),
                () -> assertEquals(0, empty.getPlayerTwoGames()),
                () -> assertEquals(2, notEmpty.getPlayerOneGames()),
                () -> assertEquals(3, notEmpty.getPlayerTwoGames())
        );
    }

    @ParameterizedTest(name="{0}")
    @MethodSource("testCases")
    void testSetTranslation(TestCase testCase) {
        GameScoring gameScoring = new GameScoring(testCase.playerOneGames, testCase.playerTwoGames);

        String result = gameScoring.getGameWinner();

        assertEquals(testCase.expected, result);
    }

    private record TestCase(int playerOneGames, int playerTwoGames, String expected) {
        public String toString() {
            return playerOneGames + "-" + playerTwoGames + " should return " + expected;
        }
    }
}
