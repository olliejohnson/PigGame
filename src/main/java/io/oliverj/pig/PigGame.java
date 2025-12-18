package io.oliverj.pig;

import io.oliverj.pig.logic.Game;

public class PigGame {
    public static void main(String[] args) {
        Game game = Game.getInstance();

        game.startGame();
    }
}
