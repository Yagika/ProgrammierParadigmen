import TestFiles.*;

/**
 * Aufgabenaufteilung:
 * - Aufgabe 1: Yana, Moritz, Larissa
 * - Aufgabe 2: Larissa
 * - Aufgabe 3: Yana, Moritz
 * - Aufgabe 4: Yana, Moritz, Larissa
 *
 * - Zusicherungen: Yana, Moritz
 * - Test: Larissa
 *
 * Untertypbeziehungen:
 * Zwischen RCounter und Counter besteht keine Untertypbeziehung:
 * - RCounter nimmt in der approved-Methode einen Parameter vom Typ RCounter entgegen (gemäß Definition). Wäre RCounter
 *      Untertyp vom Counter, könnte als Parameter für approved kein RCounter-Objekt übergeben werden, da die
 *      Kontravarianz verletzt wäre.
 * - In Counter genauso- das Problem mit binären Methoden.
 */
public class Test {
    public static void main(String[] args) {
        CounterAndRCounterTest.runTests();
        AdminSetTest.runTests();
        ApSetTest.runTests();
    }
}
