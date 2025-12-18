package io.oliverj.pig.logic;

public class Settings {
    private int numPlayers = 1;
    private int numComp = 1;

    private Difficulty difficulty = Difficulty.EASY;

    public int getNumPlayers() {
        return numPlayers;
    }

    public void setNumPlayers(int numPlayers) {
        this.numPlayers = numPlayers;
    }

    public int getNumComp() {
        return numComp;
    }

    public void setNumComp(int numComp) {
        this.numComp = numComp;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public enum Difficulty {
        EASY,
        HARD,
        NIGHTMARE
    }
}
