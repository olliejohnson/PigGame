package io.oliverj.pig.logic;

public class RiggedDie extends Die {
    private boolean isBot;

    public RiggedDie(boolean bot) {
        this.isBot = bot;
    }

    public int roll() {
        if (isBot) {
            return 6;
        }
        return 1;
    }
}
