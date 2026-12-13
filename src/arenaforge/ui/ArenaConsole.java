package arenaforge.ui;

import arenaforge.model.Arena;
import arenaforge.model.CompetitionFormat;
import arenaforge.model.Player;
import arenaforge.model.Tournament;
import arenaforge.model.TournamentStatus;

import java.util.List;
import java.util.Scanner;

// Ndërfaqja e konsolës. Është e vetmja klasë që lexon të dhëna nga përdoruesi dhe printon.
// Rregullat e biznesit ndodhen në model; kjo klasë vetëm merr kërkesat, thërret
// modelin dhe raporton rezultatin.
public class ArenaConsole {

    private final Arena arena;
    private final Scanner scanner;

    public ArenaConsole(Arena arena) {
        this.arena = arena;
        this.scanner = new Scanner(System.in);
    }

    // Cikli kryesor: shfaq menunë dhe përsëritet derisa përdoruesi të zgjedhë opsionin 0.
    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Zgjidh një opsion: ");
            // Çdo opsion thërret metodën përkatëse.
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

    // Opsioni 1: lexon të dhënat dhe i delegon Arena-s verifikimin e vlefshmërisë.
    private void handleRegisterPlayer() {
        try {
            String id = readText("ID e lojtarit (p.sh. P04): ");
            String name = readText("Emri i plotë: ");
            String nickname = readText("Pseudonimi: ");
            Player player = arena.registerPlayer(id, name, nickname);
            System.out.println("Lojtari u regjistrua me sukses: " + player);
        } catch (IllegalArgumentException e) {
            // Modeli i ka refuzuar të dhënat; shfaqet mesazhi i tij në vend që programi të ndërpritet.
            System.out.println("Gabim: " + e.getMessage());
        }
    }

    // Opsioni 2: shfaq formatet e disponueshme përmes një cikli mbi listën e tipit prind.
    private void handleCreateTournament() {
        try {
            String name = readText("Emri i turnamentit: ");
            List<CompetitionFormat> formats = arena.getFormats();
            // Polimorfizëm: e njëjta thirrje jep rezultat të ndryshëm sipas formatit konkret.
            for (int i = 0; i < formats.size(); i++) {
                System.out.println((i + 1) + ". " + formats.get(i).getFormatName()
                        + " - " + formats.get(i).describeRules());
            }
            // Zbritet 1, sepse përdoruesi numëron nga 1 ndërsa lista nga 0.
            int choice = readInt("Formati: ") - 1;
            if (choice < 0 || choice >= formats.size()) {
                throw new IllegalArgumentException("Formati i zgjedhur nuk ekziston.");
            }
            Tournament tournament = arena.createTournament(name, formats.get(choice));
            System.out.println("Turnamenti u krijua: " + tournament.getName()
                    + " (" + tournament.getFormat().getFormatName() + ")");
        } catch (IllegalArgumentException e) {
            System.out.println("Gabim: " + e.getMessage());
        }
    }

    // Opsioni 3: liston lojtarët dhe turnetë ekzistues.
    private void handleListPlayersAndTournaments() {
        System.out.println("\n--- Lojtarët e regjistruar ---");
        List<Player> players = arena.getPlayers();
        // Një listë e zbrazët është e ndryshme nga null; trajtohet me mesazh të qartë.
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

    // Shprehje switch mbi enum: prodhon një vlerë dhe kërkohet të mbulojë çdo konstante.
    // Nëse shtohet një status i ri, kompilatori tregon vendin që duhet përditësuar.
    private String formatStatusBadge(TournamentStatus status) {
        return switch (status) {
            case REGISTRATION_OPEN -> "[HAPUR] " + status.getDisplayName();
            case IN_PROGRESS -> "[AKTIV] " + status.getDisplayName();
            case COMPLETED -> "[MBYLLUR] " + status.getDisplayName();
        };
    }

    // Opsioni 4: shton një lojtar ekzistues në një turne ekzistues.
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
            // RuntimeException përfshin si IllegalArgumentException ashtu edhe IllegalStateException.
            System.out.println("Gabim: " + e.getMessage());
        }
    }

    // Opsioni 5: regjistron rezultatin e një ndeshjeje. Të gjitha verifikimet kryhen në model.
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

    // Opsioni 6: shfaq renditjen e turneut, me pikët e llogaritura sipas formatit të tij.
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

    // Lexon një rresht teksti. Për të gjitha përgjigjet përdoret nextLine().
    private String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    // Lexon një numër të plotë dhe e kërkon përsëri nëse vlera e shkruar nuk është numër.
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                // Teksti i futur ku pritet numër trajtohet me mesazh, jo me ndërprerje të programit.
                System.out.println("Ju lutem shkruani një numër të vlefshëm.");
            }
        }
    }
}