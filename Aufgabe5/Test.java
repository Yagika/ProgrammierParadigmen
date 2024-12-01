import TestFiles.*;

/**
 * Aufgabenaufteilung:
 * - Aufgabe 1: Yana, Moritz, Larissa
 * - Aufgabe 2: Larissa
 * - Aufgabe 3: Yana, Moritz
 * - Aufgabe 4: Yana, Moritz, Larissa
 * <p>
 * - Zusicherungen: Yana, Moritz
 * - Test: Larissa
 * <p>
 * Untertypbeziehungen:
 * Zwischen RCounter und Counter besteht keine Untertypbeziehung:
 * - RCounter nimmt in der approved-Methode einen Parameter vom Typ RCounter entgegen (gemäß Definition). Wäre RCounter
 * Untertyp vom Counter, könnte als Parameter für approved kein RCounter-Objekt übergeben werden, da die
 * Kontravarianz verletzt wäre.
 * - In Counter genauso- das Problem mit binären Methoden.
 * <p>
 * Zwischen AdminSet und ApSet besteht keine Untertypbeziehung:
 * -AdminSet zusätzliche Methoden hinzufügt (wie z.B. extend() und shorten()), die in ApSet nicht vorhanden sind.
 * -Jede Klasse führt unterschiedliche und unabhängige Operationen aus, was eine Spezialisierung von ApSet durch
 * AdminSet oder umgekehrt unlogisch macht.
 * -In AdminSet ist der Typparameter T auf Admin<? super X, T> eingeschränkt, während ApSet diese Einschränkung nicht hat.
 */
public class Test {
    public static void main(String[] args) {
        CounterAndRCounterTest.runTests();
        AdminSetTest.runTests();
        ApSetTest.runTests();
    }
}
