package es.nextdigital.jhony;

public class RoundScoring {
    private int playerOneScore;
    private int playerTwoScore;

    public RoundScoring() {
        this.playerOneScore = 0;
        this.playerTwoScore = 0;
    }

    public RoundScoring(int playerOneScore, int playerTwoScore) {
        this.playerOneScore = playerOneScore;
        this.playerTwoScore = playerTwoScore;
    }

    public int getPlayerOneScore() {
        return playerOneScore;
    }

    public void setPlayerOneScore(int playerOneScore) {
        this.playerOneScore = playerOneScore;
    }

    public int getPlayerTwoScore() {
        return playerTwoScore;
    }

    public void setPlayerTwoScore(int playerTwoScore) {
        this.playerTwoScore = playerTwoScore;
    }

    public String transformScoreToText() {
        return parseScoring(this.playerOneScore, this.playerTwoScore);
    }

    private String parseScoring(int playerOneScore, int playerTwoScore) {
        if (isDeuce(playerOneScore, playerTwoScore)) {
            return "Deuce";
        } else if (isGame(playerOneScore, playerTwoScore)) {
            return whoWon(playerOneScore, playerTwoScore);
        } else if (isAdvantage(playerOneScore, playerTwoScore)) {
            return whoHasAdvantage(playerOneScore, playerTwoScore);
        } else {
            if (translate(playerOneScore) == null || translate(playerTwoScore) == null) {
                return null;
            } else {
                return translate(playerOneScore) + "-" + translate(playerTwoScore);
            }
        }
    }

    public boolean isDeuce(int playerOneScore, int playerTwoScore) {
        return isMatchPoint(playerOneScore, playerTwoScore) && playerOneScore == playerTwoScore;
    }

    private boolean isGame(int playerOneScore, int playerTwoScore) {
        return (playerOneScore >= 4 || playerTwoScore >= 4) && (playerOneScore - playerTwoScore >= 2 || playerTwoScore - playerOneScore >= 2);
    }

    private String whoWon(int playerOneScore, int playerTwoScore) {
        if (playerOneScore > playerTwoScore) {
            return "Game - Player One";
        } else {
            return "Game - Player Two";
        }
    }

    private boolean isMatchPoint(int playerOneScore, int playerTwoScore) {
        return (playerOneScore == 3 && playerTwoScore == 3) || (playerOneScore > 3 || playerTwoScore > 3);
    }

    private boolean isAdvantage(int playerOneScore, int playerTwoScore) {
        return isMatchPoint(playerOneScore, playerTwoScore) && Math.abs((playerOneScore - playerTwoScore) % 2) == 1;
    }

    private String whoHasAdvantage(int playerOneScore, int playerTwoScore) {
        if (playerOneScore > playerTwoScore) {
            return "Advantage Player One";
        } else {
            return "Advantage Player Two";
        }
    }

    private String translate(int score) {
        switch (score) {
            case 0 -> {
                return "Love";
            }
            case 1 -> {
                return "Fifteen";
            }
            case 2 -> {
                return "Thirty";
            }
            case 3 -> {
                return "Forty";
            }
            default -> {
                return null;
            }
        }
    }
}