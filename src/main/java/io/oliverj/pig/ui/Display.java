package io.oliverj.pig.ui;

import io.oliverj.pig.logic.Bot;
import io.oliverj.pig.logic.Game;
import io.oliverj.pig.logic.Player;

import java.util.Comparator;
import java.util.Scanner;

import static io.oliverj.pig.logic.Settings.Difficulty.NIGHTMARE;

public class Display {

    static public void drawBotRound(Bot bot) {
        StringBuilder b = new StringBuilder();

        roundHeader(b);

        b.append(Colors.WHITE);

        b.append("--- ");
        b.append(bot.getName());
        b.append(" ---\n");

        b.append(Colors.RESET);

        b.append(drawRoundBar(bot));
        b.append('\n');

        System.out.println(b);

        // Bot Logic

        if (!bot.getAlgorithm().shouldRoll(bot)) {
            System.out.println("Bank");
            bot.storeScore();
            bot.endTurn(false);
            return;
        }

        System.out.println("Roll");
        int roll = bot.roll();

        if (roll == 1) {
            bot.endTurn(true);
            return;
        }

        bot.addScore(roll);
    }

    static public void drawPlayerRound(Player player) {
        StringBuilder b = new StringBuilder();

        roundHeader(b);

        // Set color to white
        b.append(Colors.WHITE);

        // Round Header
        b.append("--- ");
        b.append(player.getName());
        b.append(" ---\n");

        // Reset colors
        b.append(Colors.RESET);

        // Round Balance
        b.append(drawRoundBar(player));
        b.append('\n');

        b.append("1. Roll\n");
        b.append("2. Bank\n");
        b.append("> ");

        System.out.print(b);

        Scanner s = new Scanner(System.in);

        int input = s.nextInt();

        if (input == 1) {

            int roll = player.roll();

            if (roll == 1)
                player.endTurn(true);
            else
                player.addScore(roll);
        } else if (input == 2) {
            player.storeScore();
            player.endTurn(false);
        }
    }

    private static void roundHeader(StringBuilder b) {
        System.out.print("\u001B[H\u001B[2J");
        System.out.flush();

        int longestName = Game.getInstance().getPlayers()
                .stream().map(Player::getName).max(Comparator.comparingInt(String::length)).orElse("").length();

        for (Player p : Game.getInstance().getPlayers()) {
            int buffer = longestName - p.getName().length();
            b.append(p.getName());
            for (int i = 0; i < buffer; i++)
                b.append(' ');
            b.append(drawBankBar(p));
            b.append('\n');
        }
    }

    static public String drawBankBar(Player player) {
        ProgressBar bar = new ProgressBar();
        bar.setCurrent(player.getBank());

        return (Colors.CYAN + bar + Colors.RESET);
    }

    static public String drawRoundBar(Player player) {
        ProgressBar bar = new ProgressBar();
        bar.setCurrent(player.getRoundScore());

        return (Colors.BRIGHT_RED + bar + Colors.RESET);
    }
}
