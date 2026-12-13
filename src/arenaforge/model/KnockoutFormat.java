package arenaforge.model;

import java.util.List;

// Nënklasë tjetër e CompetitionFormat, me rregull të ndryshëm nga liga: lojtari që
// humb eliminohet. Të dy nënklasat përgjigjen në mënyrë të ndryshme të së njëjtës metodë.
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
            // Humbja çon në eliminim, ndaj pikët bëhen zero menjëherë.
            if (winner != null && !winner.equals(player)) {
                return 0;
            }
            // Çdo fitore vlerësohet me 5 pikë.
            if (winner != null && winner.equals(player)) {
                points += 5;
            }
        }
        return points;
    }

    // Mbishkruan hook-un e klasës prind: në eliminim direkt nuk lejohet barazimi.
    @Override
    protected boolean allowsDraw() {
        return false;
    }

    @Override
    public String describeRules() {
        return "5 pikë për fitore, humbësi eliminohet, pa barazim";
    }
}