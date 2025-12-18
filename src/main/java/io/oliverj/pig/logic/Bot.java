package io.oliverj.pig.logic;

import io.oliverj.pig.logic.algorithm.Algorithm;
import io.oliverj.pig.logic.algorithm.ExpectedValueAlgorithm;
import io.oliverj.pig.logic.algorithm.NightmareAlgorithm;
import io.oliverj.pig.logic.algorithm.OptimalAlgorithm;
import io.oliverj.pig.ui.Display;

public class Bot extends Player {

    private int playCounter = 0;

    private boolean endTurn;

    private final Algorithm algorithm;

    private final String name;

    public Bot(String name) {
        super();

        this.name = name;

        if (Game.getInstance().getSettings().getDifficulty() == Settings.Difficulty.NIGHTMARE)
            die = new RiggedDie(true);

        if (Game.getInstance().getSettings().getDifficulty() == Settings.Difficulty.HARD)
            algorithm = new OptimalAlgorithm();
        else if (Game.getInstance().getSettings().getDifficulty() == Settings.Difficulty.NIGHTMARE)
            algorithm = new NightmareAlgorithm();
        else
            algorithm = new ExpectedValueAlgorithm();
    }

    @Override
    public void playRound() {
        while (!endTurn) {
            Display.drawBotRound(this);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        this.endTurn = false;
    }

    @Override
    public boolean isComputer() {
        return true;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void endTurn(boolean one) {
        this.endTurn = true;

        if (one)
            this.addScore(-this.getRoundScore());
    }

    public void incPlay() {
        playCounter++;
    }

    public void resetPlay() {
        playCounter = 0;
    }

    public int getPlayCounter() {
        return playCounter;
    }

    public Algorithm getAlgorithm() {
        return algorithm;
    }
}
