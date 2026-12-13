package arenaforge.model;

import java.util.Objects;

// Klasa Player ruan të dhënat e një lojtari. Konsiderohet entitet, pra dy lojtarë
// janë i njëjti nëse identifikohen nga e njëjta ID.
public class Player {

    // ID e lojtarit nuk ndryshon pas krijimit, prandaj deklarohet final.
    private final String id;
    // Emri dhe pseudonimi mund të përditësohen, prandaj kanë metodë setter.
    private String name;
    private String nickname;

    public Player(String id, String name, String nickname) {
        // Konstruktori refuzon vlerat e pavlefshme, duke garantuar që objekti
        // nuk mund të ekzistojë në gjendje të pasaktë.
        this.id = validateText(id, "ID e lojtarit nuk mund të jetë bosh.");
        setName(name);
        setNickname(nickname);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // Setteri verifikon vlerën e re përpara se ta pranojë.
    public void setName(String name) {
        this.name = validateText(name, "Emri i lojtarit nuk mund të jetë bosh.");
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = validateText(nickname, "Pseudonimi nuk mund të jetë bosh.");
    }

    // Metodë ndihmëse private: refuzon tekstin null ose bosh dhe heq hapësirat e tepërta.
    private String validateText(String value, String errorMessage) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(errorMessage);
        }
        return value.trim();
    }

    // Barazia përcaktohet nga ID-ja. Kjo ndryshon nga operatori ==, i cili
    // krahason nëse dy referenca tregojnë të njëjtin objekt në memorie.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Player other)) return false;
        return Objects.equals(id, other.id);
    }

    // Në përputhje me kontratën e hashCode, objektet e barabarta kthejnë të njëjtën vlerë hash.
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // Paraqitja tekstuale e lojtarit, e përdorur gjatë shfaqjes në konsolë.
    @Override
    public String toString() {
        return id + " - " + name + " (\"" + nickname + "\")";
    }
}