package arenaforge.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

// Klasa Tournament mban informacionin e një turneu, pjesëmarrësit dhe ndeshjet e tij.
// Ajo është zotëruese e listave të veta, të cilat nuk ndryshohen nga jashtë.
public class Tournament {

    private final String name;
    // Formati është i tipit prind; në praktikë mund të jetë LeagueFormat ose KnockoutFormat.
    private final CompetitionFormat format;
    private TournamentStatus status;
    // Referenca e listës nuk ndryshon (final), por përmbajtja e saj po.
    private final List<Player> participants;
    private final List<Match> matches;

    public Tournament(String name, CompetitionFormat format) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Emri i turnamentit nuk mund të jetë bosh.");
        }
        this.name = name.trim();
        this.format = Objects.requireNonNull(format, "Formati i turnamentit nuk mund të jetë null.");
        this.status = TournamentStatus.REGISTRATION_OPEN;
        this.participants = new ArrayList<>();
        this.matches = new ArrayList<>();
    }

    // Shton një lojtar, vetëm nëse faza e regjistrimit është ende e hapur.
    public void addPlayer(Player player) {
        Objects.requireNonNull(player, "Lojtari nuk mund të jetë null.");
        if (status != TournamentStatus.REGISTRATION_OPEN) {
            throw new IllegalStateException("Regjistrimet janë mbyllur për këtë turnament.");
        }
        // Metoda contains përdor equals, pra krahason ID-të e lojtarëve.
        if (participants.contains(player)) {
            throw new IllegalArgumentException("Lojtari është regjistruar tashmë në këtë turnament.");
        }
        participants.add(player);
    }

    // Regjistron rezultatin e një ndeshjeje. Rregullat zbatohen këtu, jo në konsolë.
    public void recordMatchResult(Player player1, Player player2, int score1, int score2) {
        if (status.isFinished()) {
            throw new IllegalStateException("Turnamenti ka përfunduar; nuk mund të shtohen ndeshje.");
        }
        if (!participants.contains(player1) || !participants.contains(player2)) {
            throw new IllegalArgumentException("Të dy lojtarët duhet të jenë pjesëmarrës në turnament.");
        }
        // Delegim: formati vendos nëse rezultati pranohet, pa e ditur klasa se cili format është.
        if (!format.acceptsResult(score1, score2)) {
            throw new IllegalArgumentException("Ky format nuk lejon barazim.");
        }
        // Ndeshja e parë e kalon turneun nga faza e regjistrimit në fazën e zhvillimit.
        if (status == TournamentStatus.REGISTRATION_OPEN) {
            this.status = TournamentStatus.IN_PROGRESS;
        }
        Match match = new Match(player1, player2);
        match.recordResult(score1, score2);
        matches.add(match);
    }

    // Mbyll turneun. Përdoret metodë me qëllim të caktuar në vend të një setteri të lirë.
    public void complete() {
        this.status = TournamentStatus.COMPLETED;
    }

    // Delegim te formati. Polimorfizmi siguron që secili format të llogarisë pikët sipas rregullit të vet.
    // Lista kalohet si e pandryshueshme, që formati ta lexojë por jo ta modifikojë.
    public int getPointsFor(Player player) {
        return format.calculatePoints(player, Collections.unmodifiableList(matches));
    }

    // Kthen lojtarët të renditur nga ai me më shumë pikë te ai me më pak.
    public List<Player> getStandings() {
        // Punohet me një kopje, që renditja e listës origjinale të mos ndryshohet.
        List<Player> ranked = new ArrayList<>(participants);
        ranked.sort(Comparator.comparingInt(this::getPointsFor).reversed());
        return ranked;
    }

    public String getName() {
        return name;
    }

    public CompetitionFormat getFormat() {
        return format;
    }

    public TournamentStatus getStatus() {
        return status;
    }

    // Kopje mbrojtëse: kthehet një kopje e listës, që pjesa e jashtme të mos e ndryshojë origjinalin.
    public List<Player> getParticipants() {
        return new ArrayList<>(participants);
    }

    public List<Match> getMatches() {
        return new ArrayList<>(matches);
    }

    // Dy turne konsiderohen të njëjtë nëse kanë të njëjtin emër, pavarësisht shkronjave të mëdha ose të vogla.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Tournament other)) return false;
        return name.equalsIgnoreCase(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }
}