package arenaforge.model;

import java.util.Objects;

public class Match {
    private final Player player1;
    private final Player player2;
    private int score1;
    private int score2;
    private boolean played;

    public Match(Player player1, Player player2) {
        this.player1 = Objects.requireNonNull(player1, "Lojtari 1 nuk mund të jetë null.");
        this.player2 = Objects.requireNonNull(player2, "Lojtari 2 nuk mund të jetë null.");
        if (this.player1.equals(this.player2)) {
            throw new IllegalArgumentException("Një lojtar nuk mund të luajë kundër vetes.");
        }
        this.played = false;
    }

    public void recordResult(int score1, int score2) {
        if (score1 < 0 || score2 < 0) {
            throw new IllegalArgumentException("Pikët e ndeshjes nuk mund të jenë negative.");
        }
        this.score1 = score1;
        this.score2 = score2;
        this.played = true;
    }

    public Player getWinner() {
        if (!played || score1 == score2) {
            return null;
        }
        return score1 > score2 ? player1 : player2;
    }

    public boolean involves(Player player) {
        return player1.equals(player) || player2.equals(player);
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }

    public int getScore1() {
        return score1;
    }

    public int getScore2() {
        return score2;
    }

    public boolean isPlayed() {
        return played;
    }
}