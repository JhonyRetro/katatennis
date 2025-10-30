package es.nextdigital.jhony;

import java.util.Random;

public class Match {
    private final RoundScoring roundScoring;
    private final GameScoring gameScoring;
    private final Player playerOne = new Player();
    private final Player playerTwo = new Player();
    private final Random rng = new Random();

    public Match() {
        this.roundScoring = new RoundScoring();
        this.gameScoring = new GameScoring();
    }

    public String runSimulation() {
        String winner = null;
        int i = 1;
        System.out.println("---------- Round " + i + " ----------");
        while (winner == null) {
            scoreSet();
            System.out.println(roundScoring.transformScoreToText());
            if (roundScoring.transformScoreToText().contains("Game")) {
                System.out.println(gameScoring.getGameWinner() + " (" + playerOne.getSets() + "-" + playerTwo.getSets() + ")");
                i++;
                winner = whoWon();
                if (winner == null){
                    System.out.println("---------- Round " + i + " ----------");
                }
            }
        }
        System.out.println("\n" + winner);
        return winner;
    }

    private void scoreSet() {
        scoreGame();
        gameScoring.setPlayerOneGames(this.playerOne.getGames());
        gameScoring.setPlayerTwoGames(this.playerTwo.getGames());

        if (gameScoring.getGameWinner().contains("Player One")) {
            addSet(playerOne);
            voidGames();
        } else if (gameScoring.getGameWinner().contains("Player Two")) {
            addSet(playerTwo);
            voidGames();
        }
    }

    private void scoreGame() {
        score();
        roundScoring.setPlayerOneScore(playerOne.getScore());
        roundScoring.setPlayerTwoScore(playerTwo.getScore());

        if (roundScoring.transformScoreToText().contains("Game - Player One")) {
            addGame(this.playerOne);
            voidScoring();
        } else if (roundScoring.transformScoreToText().contains("Game - Player Two")) {
            addGame(this.playerTwo);
            voidScoring();
        }
    }

    private void score() {
        if (whoScored() == 0) {
            addScoring(this.playerOne);
        } else {
            addScoring(this.playerTwo);
        }
    }

    private void voidGames() {
        this.playerOne.setGames(0);
        this.playerTwo.setGames(0);
    }

    private void voidScoring() {
        this.playerOne.setScore(0);
        this.playerTwo.setScore(0);
    }

    private void addSet(Player player) {
        player.setSets(player.getSets() + 1);
    }

    private void addGame(Player player) {
        player.setGames(player.getGames() + 1);
    }

    private void addScoring(Player player) {
        player.setScore(player.getScore() + 1);
    }

    private int whoScored() {
        return rng.nextInt(2);
    }

    private String whoWon() {
        if (isMatchOver()) {
            if (playerOne.getSets() > playerTwo.getSets()) {
                return "Player 1 wins the game!";
            } else {
                return "Player 2 wins the game!";
            }
        }
        return null;
    }

    private boolean isMatchOver() {
        return this.playerOne.getSets() >= 3 || this.playerTwo.getSets() >= 3;
    }

}
