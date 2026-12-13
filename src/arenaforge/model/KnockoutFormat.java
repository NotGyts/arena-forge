package arenaforge.model;

import java.util.List;

public class KnockoutFormat extends CompetitionFormat {
    public KnockoutFormat() {
        super("Eliminim Direkte (Knockout)");
    }

    @Override
    public int calculatePoints(Player player, List<Match> matches) {
        int points = 0;
        for (Match match : matches) {
            if (!match.isPlayed() || !match.involves(player)) {
                continue;
            }
            Player winner = match.getWinner();
            if (winner != null && !winner.equals(player)) {
                return 0;
            }
            if (winner != null && winner.equals(player)) {
                points += 5;
            }
        }
        return points;
    }
}