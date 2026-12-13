package arenaforge.model;

import java.util.List;

public abstract class CompetitionFormat {
    private final String formatName;

    protected CompetitionFormat(String formatName) {
        if (formatName == null || formatName.isBlank()) {
            throw new IllegalArgumentException("Emri i formatit nuk mund të jetë bosh.");
        }
        this.formatName = formatName.trim();
    }

    public String getFormatName() {
        return formatName;
    }

    public abstract int calculatePoints(Player player, List<Match> matches);
}