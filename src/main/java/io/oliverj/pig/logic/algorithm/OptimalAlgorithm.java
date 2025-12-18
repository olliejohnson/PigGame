package io.oliverj.pig.logic.algorithm;

import io.oliverj.pig.logic.Bot;
import io.oliverj.pig.logic.Game;
import io.oliverj.pig.logic.Player;

// TODO: Complete Optimal Algorithm
public class OptimalAlgorithm implements Algorithm {
    @Override
    public boolean shouldRoll(Bot bot) {
        Player opponent = Game.getInstance().getPlayers().getFirst();

        int i = bot.getBank();
        int j = opponent.getBank();
        int k = bot.getRoundScore();

        if (i + k >= 100)
            return false;

        int delta = 0;

        return true;
    }
}
