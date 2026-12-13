package arenaforge.model;

import java.util.List;

// Nënklasë e CompetitionFormat (marrëdhënie "është-një"). Implementon sistemin e ligës,
// ku pikët grumbullohen gjatë të gjitha ndeshjeve.
public class LeagueFormat extends CompetitionFormat {

    public LeagueFormat() {
        // Thërret konstruktorin e klasës prind.
        super("Sistem Lige");
    }

    // Shënimi @Override kërkon nga kompilatori të verifikojë që metoda ekziston te klasa prind.
    @Override
    public int calculatePoints(Player player, List<Match> matches) {
        int points = 0;
        // Cikli for-each kalon nëpër çdo ndeshje në listë.
        for (Match match : matches) {
            // Kalohen ndeshjet e palojtura dhe ato ku lojtari nuk merr pjesë.
            if (!match.isPlayed() || !match.involves(player)) {
                continue;
            }
            Player winner = match.getWinner();
            if (winner == null) {
                points += 1;   // barazim: 1 pikë
            } else if (winner.equals(player)) {
                points += 3;   // fitore: 3 pikë
            }                  // humbje: 0 pikë
        }
        return points;
    }

    @Override
    public String describeRules() {
        return "3 pikë për fitore, 1 për barazim, 0 për humbje";
    }
}