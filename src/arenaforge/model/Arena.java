package arenaforge.model;

import java.util.ArrayList;
import java.util.List;

// Klasa Arena mban listat e lojtarëve dhe turneve dhe menaxhon shtimin e tyre.
// Është e vetmja klasë që shton elemente në këto lista.
public class Arena {

    private final List<Player> players;
    private final List<Tournament> tournaments;
    // Lista e formateve të disponueshme. Tipi i listës është klasa prind, ndërsa
    // elementet janë objekte të nënklasave.
    private final List<CompetitionFormat> formats;

    public Arena() {
        this.players = new ArrayList<>();
        this.tournaments = new ArrayList<>();
        this.formats = new ArrayList<>();
        // Një listë e tipit prind mund të përmbajë objekte të çdo nënklase të tij.
        this.formats.add(new LeagueFormat());
        this.formats.add(new KnockoutFormat());
    }

    // Krijon dhe regjistron një lojtar të ri, duke refuzuar ID-të e dyfishta.
    public Player registerPlayer(String id, String name, String nickname) {
        Player player = new Player(id, name, nickname);
        // Metoda contains përdor equals të klasës Player, pra verifikon ID-në.
        if (players.contains(player)) {
            throw new IllegalArgumentException("Ekziston një lojtar me ID: " + id);
        }
        players.add(player);
        return player;
    }

    // Krijon një turne të ri, duke refuzuar emrat e dyfishtë.
    public Tournament createTournament(String name, CompetitionFormat format) {
        Tournament tournament = new Tournament(name, format);
        if (tournaments.contains(tournament)) {
            throw new IllegalArgumentException("Ekziston një turnament me emrin: " + name);
        }
        tournaments.add(tournament);
        return tournament;
    }

    // Kërkon një lojtar sipas ID-së. Kthen null nëse nuk gjendet.
    public Player findPlayerById(String id) {
        if (id == null) return null;
        for (Player p : players) {
            if (p.getId().equalsIgnoreCase(id.trim())) {
                return p;
            }
        }
        return null;
    }

    // Kërkon një turne sipas emrit. Kthen null nëse nuk gjendet.
    public Tournament findTournamentByName(String name) {
        if (name == null) return null;
        for (Tournament t : tournaments) {
            if (t.getName().equalsIgnoreCase(name.trim())) {
                return t;
            }
        }
        return null;
    }

    // Kopje mbrojtëse: kthehet një kopje, që lista e brendshme të mos modifikohet nga jashtë.
    public List<Player> getPlayers() {
        return new ArrayList<>(players);
    }

    public List<Tournament> getTournaments() {
        return new ArrayList<>(tournaments);
    }

    public List<CompetitionFormat> getFormats() {
        return new ArrayList<>(formats);
    }

    // Krijon të dhëna shembull gjatë nisjes së programit.
    public void seedSampleData() {
        Player ada = registerPlayer("P01", "Ada Lovelace", "Analytical");
        Player alan = registerPlayer("P02", "Alan Turing", "Enigma");
        Player grace = registerPlayer("P03", "Grace Hopper", "Compiler");

        // Pozicioni 0 është LeagueFormat, pozicioni 1 është KnockoutFormat.
        Tournament winterCup = createTournament("Winter Cup", formats.get(0));
        winterCup.addPlayer(ada);
        winterCup.addPlayer(alan);
        winterCup.addPlayer(grace);
        winterCup.recordMatchResult(ada, alan, 2, 1);
        winterCup.recordMatchResult(alan, grace, 1, 1);

        Tournament blitzOpen = createTournament("Blitz Open", formats.get(1));
        blitzOpen.addPlayer(ada);
        blitzOpen.addPlayer(grace);
        blitzOpen.recordMatchResult(grace, ada, 3, 0);
    }
}