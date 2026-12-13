package arenaforge.model;

import java.util.List;

// Klasë abstrakte: nuk mund të instancohet drejtpërdrejt. Ajo përcakton çfarë
// funksionaliteti duhet të ofrojë çdo format konkurrimi, ndërsa mënyra e llogaritjes
// së pikëve u lihet nënklasave.
public abstract class CompetitionFormat {

    private final String formatName;

    // Konstruktori është protected, pra mund të thirret vetëm nga nënklasat përmes super.
    protected CompetitionFormat(String formatName) {
        if (formatName == null || formatName.isBlank()) {
            throw new IllegalArgumentException("Emri i formatit nuk mund të jetë bosh.");
        }
        this.formatName = formatName.trim();
    }

    public String getFormatName() {
        return formatName;
    }

    // Metodë abstrakte: nuk ka trup dhe çdo nënklasë konkrete është e detyruar ta zbatojë.
    // Është baza e polimorfizmit, pasi secili format e implementon ndryshe.
    public abstract int calculatePoints(Player player, List<Match> matches);

    // Metodë abstrakte: secili format përshkruan rregullat e veta.
    public abstract String describeRules();

    // Metodë "hook": ka sjellje të paracaktuar (lejon barazim), të cilën nënklasat
    // mund ta mbishkruajnë kur rregullat e tyre e kërkojnë.
    protected boolean allowsDraw() {
        return true;
    }

    // Verifikon nëse rezultati i dhënë pranohet nga ky format.
    public boolean acceptsResult(int score1, int score2) {
        return score1 != score2 || allowsDraw();
    }
}