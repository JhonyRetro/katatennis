package es.nextdigital.jhony;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class MatchTest {
    @Test
    void resultOfMatchSimulationShouldNotBeNull() {
        Match match = new Match();

        String result = match.runSimulation();

        assertNotNull(result);
    }
}
