package io.oliverj.pig.logic;

import io.oliverj.pig.ui.Display;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Game {
    private static Game instance;

    private Settings settings;

    private List<Player> players = new ArrayList<>();
    private Player winner;

    public Game() {
        this.settings = new Settings();
    }

    private void setupGame() {
        Scanner s = new Scanner(System.in);

        System.out.print("configure? ");
        char configure = s.nextLine().charAt(0);

        if (configure == 'y')
            settings();

        for (int i = 0; i < settings.getNumPlayers(); i++)
            addPlayer();

        for (int i = 0; i < settings.getNumComp(); i++)
            addBot("Computer " + (i+1));
    }

    private void addPlayer() {
        Scanner s = new Scanner(System.in);

        System.out.print("Name: ");
        String name = s.nextLine();

        if (name.isEmpty())
            name = "Player 1";

        players.add(new HumanPlayer(name));
    }

    private void addBot(String name) {
        players.add(new Bot(name));
    }

    private void settings() {
        Scanner s = new Scanner(System.in);
        System.out.print("Number of players: ");
        int players = s.nextInt();

        System.out.println("Difficulty");
        System.out.println("1. Easy");
        System.out.println("2. Hard (Not Implemented)");
        System.out.println("3. Nightmare (Impossible)");
        System.out.print("> ");

        int difficulty = s.nextInt();

        Settings.Difficulty d = Settings.Difficulty.EASY;
        d = switch (difficulty) {
            case 1 -> Settings.Difficulty.EASY;
            case 2 -> Settings.Difficulty.HARD;
            case 3 -> Settings.Difficulty.NIGHTMARE;
            default -> d;
        };

        settings.setNumPlayers(players);

        if (settings.getNumPlayers() == 1)
            settings.setNumComp(1);
        else if (settings.getNumPlayers() > 1)
            settings.setNumComp(0);
        else {
            System.out.print("Number of computers: ");
            int count = s.nextInt();
            settings.setNumComp(count);
        }
        settings.setDifficulty(d);
    }

    public void startGame() {
        setupGame();

        int cc = 1;
        while (winner == null) {
            for (var player : players) {
                if (!player.isComputer()) {
                    System.out.println(player.getName());
                } else {
                    System.out.println("Computer " + cc);
                    cc++;
                }

                player.playRound();

                if (player.getBank() >= 100) {
                    winner = player;
                    break;
                }
            }
            cc = 1;
        }

        StringBuilder b = new StringBuilder();

        System.out.print("\u001B[H\u001B[2J");
        System.out.flush();

        int longestName = Game.getInstance().getPlayers()
                .stream().map(Player::getName).max(Comparator.comparingInt(String::length)).orElse("").length();

        for (Player p : Game.getInstance().getPlayers()) {
            int buffer = longestName - p.getName().length();
            b.append(p.getName());
            for (int i = 0; i < buffer; i++)
                b.append(' ');
            b.append(Display.drawBankBar(p));
            b.append('\n');
        }

        System.out.println(b);

        System.out.println(winner.getName() + " won!");
    }

    public List<Player> getPlayers() {
        return players;
    }

    public static Game getInstance() {
        if (instance == null)
            instance = new Game();
        return instance;
    }

    public Settings getSettings() {
        return settings;
    }
}
