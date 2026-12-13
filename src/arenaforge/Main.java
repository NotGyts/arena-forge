package arenaforge;

import arenaforge.model.Arena;
import arenaforge.ui.ArenaConsole;

public class Main {
    public static void main(String[] args) {
        Arena arena = new Arena();
        arena.seedSampleData();
        ArenaConsole console = new ArenaConsole(arena);
        console.run();
    }
}