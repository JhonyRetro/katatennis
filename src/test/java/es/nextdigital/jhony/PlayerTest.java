package es.nextdigital.jhony;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {
    static Stream<TestCase> testCases() {
        return Stream.of(
                new TestCase(2, 0, 1),
                new TestCase((int) 3.4, 4 + 7, 0)
        );
    }

    @Test
    void testPlayerCreation() {
        Player player = new Player();
        assertNotNull(player);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("testCases")
    void testPlayerAttributeModification(TestCase testCase) {
        Player player = new Player();

        player.setScore(testCase.score);
        player.setGames(testCase.games);
        player.setSets(testCase.sets);

        assertAll(
                () -> assertEquals(testCase.score, player.getScore()),
                () -> assertEquals(testCase.games, player.getGames()),
                () -> assertEquals(testCase.sets, player.getSets())
        );
    }

    private record TestCase(int score, int games, int sets) {
    }
}
