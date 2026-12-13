package arenaforge.model;

// Tip enumerativ që përcakton bashkësinë e fiksuar të gjendjeve të një turneu.
// Çdo konstante mban dy vlera: emërtimin për shfaqje dhe treguesin e përfundimit.
public enum TournamentStatus {

    REGISTRATION_OPEN("Regjistrimet e hapura", false),
    IN_PROGRESS("Në zhvillim", false),
    COMPLETED("I përfunduar", true);

    // Fushat deklarohen final, pasi vlerat caktohen një herë dhe nuk ndryshojnë më.
    private final String displayName;
    private final boolean finished;

    // Konstruktori ekzekutohet një herë për secilën konstante të enum-it.
    TournamentStatus(String displayName, boolean finished) {
        this.displayName = displayName;
        this.finished = finished;
    }

    // Kthen emërtimin që i paraqitet përdoruesit.
    public String getDisplayName() {
        return displayName;
    }

    // Tregon nëse turneu ka përfunduar; përdoret për të ndaluar shtimin e ndeshjeve të reja.
    public boolean isFinished() {
        return finished;
    }
}