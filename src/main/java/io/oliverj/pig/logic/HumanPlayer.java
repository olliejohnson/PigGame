package io.oliverj.pig.logic;

import io.oliverj.pig.ui.Display;

public class HumanPlayer extends Player {
    private final String name;

    private boolean endTurn = false;

    public HumanPlayer(String name) {
        super();
        this.name = name;

        if (Game.getInstance().getSettings().getDifficulty() == Settings.Difficulty.NIGHTMARE)
            die = new RiggedDie(false);
    }

    @Override
    public void playRound() {
        while (!endTurn) {
            Display.drawPlayerRound(this);
        }

        this.endTurn = false;
    }

    @Override
    public void endTurn(boolean one) {
        this.endTurn = true;
        if (one)
            this.addScore(-this.getRoundScore());
    }

    @Override
    public boolean isComputer() {
        return false;
    }

    @Override
    public String getName() {
        return name;
    }
}
