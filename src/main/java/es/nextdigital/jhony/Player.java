package es.nextdigital.jhony;

public class Player {
    private int score;
    private int games;
    private int sets;

    public Player() {
        this.score = 0;
        this.games = 0;
        this.sets = 0;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getGames() {
        return games;
    }

    public void setGames(int games) {
        this.games = games;
    }

    public int getSets() {
        return sets;
    }

    public void setSets(int sets) {
        this.sets = sets;
    }
}
