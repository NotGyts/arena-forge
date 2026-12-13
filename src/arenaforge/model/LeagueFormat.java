package arenaforge.model;

import java.util.List;

public class LeagueFormat extends CompetitionFormat {
    public LeagueFormat() {
        super("Sistem Lige");
    }

    @Override
    public int calculatePoints(Player player, List<Match> matches) {
        int points = 0;
        for (Match match : matches) {
            if (!match.isPlayed() || !match.involves(player)) {
                continue;
            }
            Player winner = match.getWinner();
            if (winner == null) {
                points += 1;
            } else if (winner.equals(player)) {
                points += 3;
            }
        }
        return points;
    }
}