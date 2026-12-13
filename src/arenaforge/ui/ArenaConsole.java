package arenaforge.ui;

import arenaforge.model.Arena;
import arenaforge.model.CompetitionFormat;
import arenaforge.model.KnockoutFormat;
import arenaforge.model.LeagueFormat;
import arenaforge.model.Player;
import arenaforge.model.Tournament;
import arenaforge.model.TournamentStatus;

import java.util.List;
import java.util.Scanner;

public class ArenaConsole {
    private final Arena arena;
    private final Scanner scanner;

    public ArenaConsole(Arena arena) {
        this.arena = arena;
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Zgjidh një opsion: ");
            switch (choice) {
                case 1 -> handleRegisterPlayer();
                case 2 -> handleCreateTournament();
                case 3 -> handleListPlayersAndTournaments();
                case 4 -> handleAddPlayerToTournament();
                case 5 -> handleRecordMatchResult();
                case 6 -> handleShowStandings();
                case 0 -> {
                    System.out.println("Duke mbyllur Arena Forge. Mirupafshim!");
                    running = false;
                }
                default -> System.out.println("Opsion i pavlefshëm. Zgjidh një numër nga menuja.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== ARENA FORGE ===");
        System.out.println("1. Regjistrimi i një lojtari të ri");
        System.out.println("2. Krijimi i një turnamenti");
        System.out.println("3. Shfaqja e lojtarëve dhe turnamenteve");
        System.out.println("4. Shtimi i lojtarëve në një turnament");
        System.out.println("5. Regjistrimi i rezultateve të ndeshjeve");
        System.out.println("6. Shfaqja e renditjes së turnamentit");
        System.out.println("0. Dalja");
    }

    private void handleRegisterPlayer() {
        try {
            String id = readText("ID e lojtarit (p.sh. P04): ");
            String name = readText("Emri i plotë: ");
            String nickname = readText("Pseudonimi: ");
            Player player = arena.registerPlayer(id, name, nickname);
            System.out.println("Lojtari u regjistrua me sukses: " + player);
        } catch (IllegalArgumentException e) {
            System.out.println("Gabim: " + e.getMessage());
        }
    }

    private void handleCreateTournament() {
        try {
            String name = readText("Emri i turnamentit: ");
            System.out.println("Zgjidh formatin: 1. Sistem Lige | 2. Eliminim Direkte (Knockout)");
            int formatChoice = readInt("Formati: ");
            CompetitionFormat format = switch (formatChoice) {
                case 1 -> new LeagueFormat();
                case 2 -> new KnockoutFormat();
                default -> throw new IllegalArgumentException("Formati i zgjedhur nuk ekziston.");
            };
            Tournament tournament = arena.createTournament(name, format);
            System.out.println("Turnamenti u krijua: " + tournament.getName() + " (" + format.getFormatName() + ")");
        } catch (IllegalArgumentException e) {
            System.out.println("Gabim: " + e.getMessage());
        }
    }

    private void handleListPlayersAndTournaments() {
        System.out.println("\n--- Lojtarët e regjistruar ---");
        List<Player> players = arena.getPlayers();
        if (players.isEmpty()) {
            System.out.println("Nuk ka lojtarë të regjistruar.");
        } else {
            for (Player p : players) {
                System.out.println("- " + p);
            }
        }

        System.out.println("\n--- Turnamentet ---");
        List<Tournament> tournaments = arena.getTournaments();
        if (tournaments.isEmpty()) {
            System.out.println("Nuk ka turnamente.");
        } else {
            for (Tournament t : tournaments) {
                String badge = formatStatusBadge(t.getStatus());
                System.out.println("- " + t.getName() + " | Formati: " + t.getFormat().getFormatName()
                        + " | Statusi: " + badge + " | Pjesëmarrës: " + t.getParticipants().size());
            }
        }
    }

    private String formatStatusBadge(TournamentStatus status) {
        return switch (status) {
            case REGISTRATION_OPEN -> "[HAPUR] " + status.getDisplayName();
            case IN_PROGRESS -> "[AKTIV] " + status.getDisplayName();
            case COMPLETED -> "[MBYLLUR] " + status.getDisplayName();
        };
    }

    private void handleAddPlayerToTournament() {
        try {
            String tournamentName = readText("Emri i turnamentit: ");
            Tournament tournament = arena.findTournamentByName(tournamentName);
            if (tournament == null) {
                System.out.println("Turnamenti nuk u gjet.");
                return;
            }
            String playerId = readText("ID e lojtarit: ");
            Player player = arena.findPlayerById(playerId);
            if (player == null) {
                System.out.println("Lojtari nuk u gjet.");
                return;
            }
            tournament.addPlayer(player);
            System.out.println(player.getNickname() + " u shtua në " + tournament.getName() + ".");
        } catch (RuntimeException e) {
            System.out.println("Gabim: " + e.getMessage());
        }
    }

    private void handleRecordMatchResult() {
        try {
            String tournamentName = readText("Emri i turnamentit: ");
            Tournament tournament = arena.findTournamentByName(tournamentName);
            if (tournament == null) {
                System.out.println("Turnamenti nuk u gjet.");
                return;
            }
            String id1 = readText("ID e lojtarit 1: ");
            String id2 = readText("ID e lojtarit 2: ");
            Player p1 = arena.findPlayerById(id1);
            Player p2 = arena.findPlayerById(id2);
            if (p1 == null || p2 == null) {
                System.out.println("Njëri ose të dy lojtarët nuk u gjetën.");
                return;
            }
            int score1 = readInt("Pikët për " + p1.getNickname() + ": ");
            int score2 = readInt("Pikët për " + p2.getNickname() + ": ");
            tournament.recordMatchResult(p1, p2, score1, score2);
            System.out.println("Rezultati u regjistrua me sukses.");
        } catch (RuntimeException e) {
            System.out.println("Gabim: " + e.getMessage());
        }
    }

    private void handleShowStandings() {
        String tournamentName = readText("Emri i turnamentit: ");
        Tournament tournament = arena.findTournamentByName(tournamentName);
        if (tournament == null) {
            System.out.println("Turnamenti nuk u gjet.");
            return;
        }
        System.out.println("\n--- Renditja: " + tournament.getName()
                + " (" + tournament.getFormat().getFormatName() + ") ---");
        List<Player> standings = tournament.getStandings();
        if (standings.isEmpty()) {
            System.out.println("Nuk ka pjesëmarrës në këtë turnament.");
            return;
        }
        int rank = 1;
        for (Player p : standings) {
            int pts = tournament.getPointsFor(p);
            System.out.println(rank + ". " + p.getName() + " (\"" + p.getNickname() + "\") - " + pts + " pikë");
            rank++;
        }
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Ju lutem shkruani një numër të vlefshëm.");
            }
        }
    }
}