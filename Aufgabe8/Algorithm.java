import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Algorithm {

    // Funktion, die den Algorithmus rekursiv ausführt und Lösungen generiert
    public static Function<Integer, Function<Integer, Function<Integer, List<Map<Point, Integer>>>>> solve() {
        return n -> m -> k -> solveRecursive().apply(n).apply(m).apply(k);
    }

    private static Function<Integer, Function<Integer, Function<Integer, List<Map<Point, Integer>>>>> solveRecursive(/*int n, int m, int k*/) {
        return n -> m -> k -> {
            LazyBool isBaseCase = () -> n == 1 ? LazyBool.TRUE.get() : LazyBool.FALSE.get();

            return isBaseCase.ifThenElse(
                () -> {
                    // Basisfall: Wenn nur 1 Würfel übrig ist, gebe eine Lösung zurück
                    Map<Point, Integer> firstSolution = new HashMap<>();
                    firstSolution.put(new Point(0, 0), 1); // Platzierung des ersten Würfels
                    return Collections.singletonList(firstSolution);
                },
                    () -> {

                        return solveRecursive().apply(n - 1).apply(m).apply(k).stream()
                                // Zuerst: Berechne Lösungen für n-1
                                // dann für jede Lösung die möglichen Positionen für den nächsten Würfel berechnen
                                // anschließend die Lösungen bewerten und die k Lösungen zurückgeben, darunter auch die beste
                                .flatMap(solution -> getValidPositions(m).apply(solution).stream())
                                .distinct().sorted((sol1, sol2) -> evaluateSolution.apply(sol2).compareTo(evaluateSolution.apply(sol1))).limit(k)
                                .collect(Collectors.toList());
                    }
            ).get();
        };
    }

    private static Function<Map<Point,Integer>,List<Map<Point,Integer>>> getValidPositions(int m) {
        return solution -> {
            //an jeder Stelle der Map einen Würfel aufsetzen oder an angrenzenden Stellen einen Würfel hinzufügen
            return solution.entrySet().stream()
                    .flatMap(entry -> {
                        Point position = entry.getKey();
                        return Stream.of(
                                        new Point(position.x(), position.y()), // current position
                                        new Point(position.x() + 1, position.y()), // right
                                        new Point(position.x() - 1, position.y()), // left
                                        new Point(position.x(), position.y() + 1), // up
                                        new Point(position.x(), position.y() - 1)  // down
                                )
                                .map(p -> {
                                    Map<Point, Integer> newSolution = new HashMap<>(solution);
                                    newSolution.put(p, entry.getValue() + 1);
                                    return newSolution;
                                })
                                .filter(p -> checkValidSolution(solution, m).equals(LazyBool.TRUE));
                    })
                    .filter(position -> checkValidSolution(solution, m).equals(LazyBool.TRUE)).distinct().collect(Collectors.toList());
        };
    }

    public static Function<Map<Point, Integer>, Integer> evaluateSolution = solution -> {
        // Deine Bewertungslogik hier
        return solution.entrySet().stream()
                .mapToInt(Map.Entry::getValue) // Beispiel: nur die Höhe summieren
                .sum();
    };

    public static LazyBool checkValidSolution(Map<Point, Integer> solution, int m) {
        //Vorgehen: für jede Position muss auf jeder "Höhe" geprüft werden, ob alle Würfel darin gültig platziert sind
        // Eine Lösung ist an einer Position ist gültig, wenn die a) die Würfelhöhe <= m ist und
        // b) der Würfel nicht von vier Würfeln umgeben sind, die mindestens so hoch sind wie er selbst
        return () -> solution.entrySet().stream()
                .map(entry -> {
                    Point position = entry.getKey();
                    int height = entry.getValue();
                    LazyBool heightCheck = () -> height <= m ? LazyBool.TRUE.get() : LazyBool.FALSE.get();
                    return heightCheck.and(checkSurroundingWuerfel(solution, position, height));
                })
                .reduce(LazyBool::and)
                .orElse(LazyBool.TRUE)
                .get();
    }


    public static LazyBool checkSurroundingWuerfel(Map<Point, Integer> solution, Point position, int height) {
        return () -> {
            // Create pairs of directional offsets using streams
            record DirectionOffset(int dx, int dy) {}

            return Stream.of(
                    new DirectionOffset(1, 0),   // right
                    new DirectionOffset(-1, 0),  // left
                    new DirectionOffset(0, 1),   // up
                    new DirectionOffset(0, -1)   // down
            )
                    .map(dir -> new Point(position.x() + dir.dx(), position.y() + dir.dy()))
                    .map(neighborPos -> Optional.ofNullable(solution.get(neighborPos)))
                    .map(neighborHeight -> neighborHeight.map(h -> h >= height)
                            .orElse(false)
                            ? LazyBool.FALSE
                            : LazyBool.TRUE)
                    .reduce((lazy1, lazy2) -> lazy1.and(lazy2))
                    .orElse(LazyBool.TRUE)
                    .get();
        };
    }
}
