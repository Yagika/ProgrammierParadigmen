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
 * Kontravarianz verletzt wäre. Außerdem gibt RCounter RCounter für P und Path<RCounter> für T an Approvable weiter.
 * Diese Einschränkung lässt sich nicht in einer Untertypbeziehung von RCounter zu Counter abbilden.
 * - In Counter genauso- die approved-Methode nimmt einen Parameter vom Typ Counter<T> entgegen, was die Kontravarianz
 * von Eingangsparametern verletzen würde, würde eine Untertypbeziehung bestehen.
 * <p>
 * Zwischen AdminSet und ApSet besteht keine Untertypbeziehung:
 * -AdminSet zusätzliche Methoden hinzufügt (wie z.B. extend() und shorten()), die in ApSet nicht vorhanden sind. Dadurch
 * ist ApSet als Untertyp von AdminSet nicht sinnvoll, da ApSet diese Methoden nicht implementiert.
 * -In AdminSet ist der Typparameter T auf Admin<? super X, T> eingeschränkt, während ApSet diese Einschränkung nicht hat.
 *   -> AdminSet kann also nicht Untertyp vom ApSet sein, da der Typparameter im Untertyp stärker eingeschränkt wäre.
 */
public class Test_5 {
    public static void main(String[] args) {
        CounterAndRCounterTest.runTests();
        AdminSetTest.runTests();
        ApSetTest.runTests();
    }
}
