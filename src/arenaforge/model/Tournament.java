package arenaforge.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class Tournament {
    private final String name;
    private final CompetitionFormat format;
    private TournamentStatus status;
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

    public void addPlayer(Player player) {
        Objects.requireNonNull(player, "Lojtari nuk mund të jetë null.");
        if (status != TournamentStatus.REGISTRATION_OPEN) {
            throw new IllegalStateException("Regjistrimet janë mbyllur për këtë turnament.");
        }
        if (participants.contains(player)) {
            throw new IllegalArgumentException("Lojtari është regjistruar tashmë në këtë turnament.");
        }
        participants.add(player);
    }

    public void recordMatchResult(Player player1, Player player2, int score1, int score2) {
        if (status.isFinished()) {
            throw new IllegalStateException("Turnamenti ka përfunduar; nuk mund të shtohen ndeshje.");
        }
        if (!participants.contains(player1) || !participants.contains(player2)) {
            throw new IllegalArgumentException("Të dy lojtarët duhet të jenë pjesëmarrës në turnament.");
        }
        if (status == TournamentStatus.REGISTRATION_OPEN) {
            this.status = TournamentStatus.IN_PROGRESS;
        }
        Match match = new Match(player1, player2);
        match.recordResult(score1, score2);
        matches.add(match);
    }

    public int getPointsFor(Player player) {
        return format.calculatePoints(player, Collections.unmodifiableList(matches));
    }

    public List<Player> getStandings() {
        List<Player> ranked = new ArrayList<>(participants);
        ranked.sort(Comparator.comparingInt(this::getPointsFor).reversed());
        return ranked;
    }

    public void setStatus(TournamentStatus status) {
        this.status = Objects.requireNonNull(status, "Statusi nuk mund të jetë null.");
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

    public List<Player> getParticipants() {
        return new ArrayList<>(participants);
    }

    public List<Match> getMatches() {
        return new ArrayList<>(matches);
    }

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