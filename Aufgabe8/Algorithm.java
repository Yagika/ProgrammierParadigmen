import java.util.*;
import java.util.function.Function;

public class Algorithm {

    // Funktion, die den Algorithmus rekursiv ausführt und Lösungen generiert
    public static Function<Integer, Function<Integer, Function<Integer, List<Map<Point, Integer>>>>> solve() {
        return n -> m -> k -> solveRecursive(n, m, k);
    }

    private static List<Map<Point, Integer>> solveRecursive(int n, int m, int k) {
        if (n == 1) {
            //TODO n = 1 auslagern in Supplier, dann ifThenElse verwenden

            // Basisfall: Wenn nur 1 Würfel übrig ist, gebe eine Lösung zurück
            Map<Point, Integer> firstSolution = new HashMap<>();
            firstSolution.put(new Point(0, 0), 1); // Platzierung des ersten Würfels
            return Collections.singletonList(firstSolution);
        } else {
            //TODO analog zu n = 1 auslagern/ ifThenElse verwenden.

            //TODO: hier ist eigentliche Berechnung von newSolutions!
            //1. Berechne Lösungen für n-1
            // 2. Für jede Lösung einen Würfel hinzufügen an einer legalen Position, je Position eine neue Lösung. (Problem: was ist legal?)
               // Anzahl Lösungen sind: Summe (Anzahl legaler Positionen je Lösung aus Schritt "n-1 Lösung")
            // 3. Bewerte die Lösungen
            // 4. Entferne beliebige Lösungen (außer die beste), bis k Lösungen übrig sind.
                // Zum Entfernen: Lösungen können so gewählt werden, dass besser bewertete Lösungen mit höherer
                    // Wahrscheinlichkeit zurückgegeben werden als schlecht bewertete.
                    // Zurückgegebenen Lösungen sollen unterschiedliche Bewertungen haben,
            List<Map<Point, Integer>> previousSolutions = solveRecursive(n - 1, m, k);
            List<Map<Point, Integer>> newSolutions = new ArrayList<>();

            //TODO: for-Schleife durch Stream ersetzen
            for (Map<Point, Integer> solution : previousSolutions) {
                for (Point position : getValidPositions(solution, m)) {
                    // Lazy Evaluation prüfen
                    checkValidPosition(solution, position).ifThenElse(
                            () -> {
                                //TODO ist das wirklich funktional?
                                Map<Point, Integer> newSolution = new HashMap<>(solution);
                                newSolution.put(position, getNewHeight(solution, position));
                                newSolutions.add(newSolution);
                                return null;
                            },
                            () -> null
                    );
                    /*TODO remove old code
                    isValid.ifThenElse(
                            () -> {
                                Map<Point, Integer> newSolution = new HashMap<>(solution);
                                newSolution.put(position, getNewHeight(solution, position));
                                newSolutions.add(newSolution);
                                return null;
                            },
                            () -> null // Keine Aktion, wenn die Position ungültig ist
                    );*/
                }
            }

            // Bewerte die neuen Lösungen und wähle die besten k aus
            //TODO evaluateAndSelectBest geht sicher auch funktional!
            return evaluateAndSelectBest(newSolutions, k);
        }
    }

    private static List<Point> getValidPositions(Map<Point, Integer> solution, int maxHeight) {
        List<Point> validPositions = new ArrayList<>();
        // Hier könnte eine Funktion kommen, die prüft, ob die benachbarten Positionen gültig sind
        return validPositions;
    }

    private static int getNewHeight(Map<Point, Integer> solution, Point position) {
        //TODO: was macht das, und wofür ist es gut?
        return 1; // Beispielwert
    }

    private static List<Map<Point, Integer>> evaluateAndSelectBest(List<Map<Point, Integer>> solutions, int k) {
        solutions.sort(Comparator.comparingInt(Algorithm::evaluateSolution).reversed());
        return solutions.stream().limit(k).toList();
    }

    private static int evaluateSolution(Map<Point, Integer> solution) {
        // Berechne die Bewertung der Lösung basierend auf den thermischen und Sicht-Bewertungen
        return 0; // Beispielwert
    }

    public static LazyBool checkValidPosition(Map<Point, Integer> solution, Point position) {
        // Hier wird nur dann geprüft, ob die Position gültig ist, wenn es nötig ist
        return LazyBool.TRUE; // Beispielwert, könnte komplexere Logik enthalten
    }
}
