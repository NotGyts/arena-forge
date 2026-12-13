package arenaforge;

import arenaforge.model.Arena;
import arenaforge.ui.ArenaConsole;

// Klasa hyrëse e aplikacionit. Detyra e saj është vetëm inicializimi i
// komponentëve dhe nisja e programit; nuk përmban asnjë rregull biznesi.
public class Main {
    public static void main(String[] args) {
        // Krijimi i modelit, i cili ruan të dhënat dhe zbaton rregullat e sistemit.
        Arena arena = new Arena();

        // Ngarkimi i të dhënave shembull, në mënyrë që programi të ketë përmbajtje që në nisje.
        arena.seedSampleData();

        // Krijimi i ndërfaqes me përdoruesin dhe nisja e ciklit të menusë.
        ArenaConsole console = new ArenaConsole(arena);
        console.run();
    }
}