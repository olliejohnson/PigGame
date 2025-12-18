package io.oliverj.pig.logic.algorithm;

import io.oliverj.pig.logic.Bot;

public class NightmareAlgorithm implements Algorithm {
    @Override
    public boolean shouldRoll(Bot bot) {
        return bot.getRoundScore() < 100;
    }
}
