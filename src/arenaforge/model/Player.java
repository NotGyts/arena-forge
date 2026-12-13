package arenaforge.model;

import java.util.Objects;

public class Player {
    private final String id;
    private String name;
    private String nickname;

    public Player(String id, String name, String nickname) {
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

    public void setName(String name) {
        this.name = validateText(name, "Emri i lojtarit nuk mund të jetë bosh.");
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = validateText(nickname, "Pseudonimi nuk mund të jetë bosh.");
    }

    private String validateText(String value, String errorMessage) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(errorMessage);
        }
        return value.trim();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Player other)) return false;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return id + " - " + name + " (\"" + nickname + "\")";
    }
}