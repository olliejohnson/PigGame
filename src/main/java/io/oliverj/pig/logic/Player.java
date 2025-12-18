package io.oliverj.pig.logic;

public abstract class Player {
    private int roundScore;
    private int bank;

    protected Die die;

    public Player() {
        this.roundScore = 0;
        this.bank = 0;
        this.die = new Die();
    }

    public void addScore(int amount) {
        if (amount + roundScore < 100)
            this.roundScore += amount;
        else
            this.roundScore = 100;
    }

    public void storeScore() {
        if ((this.bank + this.roundScore) > 100) {
            this.bank = 100;
            this.roundScore = 0;
            return;
        }
        this.bank += this.roundScore;
        this.roundScore = 0;
    }

    public abstract void playRound();
    public abstract boolean isComputer();
    public abstract String getName();
    public abstract void endTurn(boolean one);

    public int getBank() {
        return bank;
    }

    public int getRoundScore() {
        return roundScore;
    }

    public int roll() {
        return die.roll();
    }
}
