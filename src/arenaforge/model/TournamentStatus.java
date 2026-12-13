package arenaforge.model;

public enum TournamentStatus {
    REGISTRATION_OPEN("Regjistrimet e hapura", false),
    IN_PROGRESS("Në zhvillim", false),
    COMPLETED("I përfunduar", true);

    private final String displayName;
    private final boolean finished;

    TournamentStatus(String displayName, boolean finished) {
        this.displayName = displayName;
        this.finished = finished;
    }

    public String getDisplayName() {
        return displayName;
    }

    public boolean isFinished() {
        return finished;
    }
}