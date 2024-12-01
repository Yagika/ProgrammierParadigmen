import TestFiles.AdminSetTest;
import TestFiles.ApSetTest;
import TestFiles.CounterAndRCounterTest;
import main.*;

/**
 * Aufgabenaufteilung:
 * -
 * -
 * -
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
