package es.nextdigital.jhony;

public class GameScoring {
    private int playerOneGames;
    private int playerTwoGames;

    public GameScoring() {
        this.playerOneGames = 0;
        this.playerTwoGames = 0;
    }

    public int getPlayerOneGames() {
        return playerOneGames;
    }

    public void setPlayerOneGames(int playerOneGames) {
        this.playerOneGames = playerOneGames;
    }

    public int getPlayerTwoGames() {
        return playerTwoGames;
    }

    public void setPlayerTwoGames(int playerTwoGames) {
        this.playerTwoGames = playerTwoGames;
    }

    public GameScoring(int playerOneGames, int playerTwoGames) {
        this.playerOneGames = playerOneGames;
        this.playerTwoGames = playerTwoGames;
    }

    private int getGameDistance(int playerOneGames, int playerTwoGames) {
        return Math.abs(playerOneGames - playerTwoGames);
    }

    private boolean isSetPoint() {
        return  playerOneGames >= 6 || playerTwoGames >= 6;
    }

    private boolean isTiebreak() {
        return playerOneGames >= 6 && playerTwoGames >= 6;
    }

    public String getGameWinner() {
        return parseGame(this.playerOneGames, this.playerTwoGames);
    }

    private String parseGame(int playerOneGames, int playerTwoGames) {
        if (isTiebreak()) {
            return resolveTiebreak(playerOneGames, playerTwoGames);
        } else {
            return whoWon(playerOneGames, playerTwoGames);
        }
    }

    private String whoWon(int playerOneGames, int playerTwoGames) {
        if (isSetPoint() && getGameDistance(playerOneGames, playerTwoGames) >= 2) {
            if (playerOneGames > playerTwoGames) {
                return "Player One wins the set";
            } else if (playerTwoGames > playerOneGames) {
                return "Player Two wins the set";
            }
        }
        return playerOneGames + "-" + playerTwoGames;
    }

    private String resolveTiebreak(int playerOneGames, int playerTwoGames) {
        if (playerOneGames == 6 && playerTwoGames == playerOneGames) {
            return "Tiebreak";
        } else {
            if (playerOneGames >= 7) {
                return "Player One wins the set";
            } else {
                return "Player Two wins the set";
            }
        }
    }
}
