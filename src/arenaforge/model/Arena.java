package arenaforge.model;

import java.util.ArrayList;
import java.util.List;

public class Arena {
    private final List<Player> players;
    private final List<Tournament> tournaments;

    public Arena() {
        this.players = new ArrayList<>();
        this.tournaments = new ArrayList<>();
    }

    public Player registerPlayer(String id, String name, String nickname) {
        Player player = new Player(id, name, nickname);
        if (players.contains(player)) {
            throw new IllegalArgumentException("Ekziston një lojtar me ID: " + id);
        }
        players.add(player);
        return player;
    }

    public Tournament createTournament(String name, CompetitionFormat format) {
        Tournament tournament = new Tournament(name, format);
        if (tournaments.contains(tournament)) {
            throw new IllegalArgumentException("Ekziston një turnament me emrin: " + name);
        }
        tournaments.add(tournament);
        return tournament;
    }

    public Player findPlayerById(String id) {
        if (id == null) return null;
        for (Player p : players) {
            if (p.getId().equalsIgnoreCase(id.trim())) {
                return p;
            }
        }
        return null;
    }

    public Tournament findTournamentByName(String name) {
        if (name == null) return null;
        for (Tournament t : tournaments) {
            if (t.getName().equalsIgnoreCase(name.trim())) {
                return t;
            }
        }
        return null;
    }

    public List<Player> getPlayers() {
        return new ArrayList<>(players);
    }

    public List<Tournament> getTournaments() {
        return new ArrayList<>(tournaments);
    }

    public void seedSampleData() {
        Player ada = registerPlayer("P01", "Ada Lovelace", "Analytical");
        Player alan = registerPlayer("P02", "Alan Turing", "Enigma");
        Player grace = registerPlayer("P03", "Grace Hopper", "Compiler");

        Tournament winterCup = createTournament("Winter Cup", new LeagueFormat());
        winterCup.addPlayer(ada);
        winterCup.addPlayer(alan);
        winterCup.addPlayer(grace);
        winterCup.recordMatchResult(ada, alan, 2, 1);
        winterCup.recordMatchResult(alan, grace, 1, 1);

        Tournament blitzOpen = createTournament("Blitz Open", new KnockoutFormat());
        blitzOpen.addPlayer(ada);
        blitzOpen.addPlayer(grace);
        blitzOpen.recordMatchResult(grace, ada, 3, 0);
    }
}