import java.util.Map;
import java.util.function.Function;

public class Evaluation {
    // Berechnet die thermische Bewertung eines Würfels
    private static Function<Point, Function<Integer, Function<Map<Point, Integer>, Integer>>> calculateThermalScore =
            position -> height -> solution -> {
                return solution.keySet().stream()
                        .filter(neighbor -> manhattanDistance(position, neighbor) <= 1)
                        .mapToInt(neighbor -> {
                            int neighborHeight = solution.get(neighbor);
                            return Math.abs(neighborHeight - height) <= 1 ? 2 : 1;
                        })
                        .sum();
            };

    // Berechnet die Aussichtsbewertung eines Würfels
    private static Function<Point, Function<Integer, Function<Map<Point, Integer>, Integer>>> calculateViewScore =
            position -> height -> solution -> {
                int baseViewScore = height * 3;

                int blockedViewScore = solution.keySet().stream()
                        .filter(neighbor -> manhattanDistance(position, neighbor) <= 2)
                        .mapToInt(neighbor -> {
                            int neighborHeight = solution.get(neighbor);
                            return neighborHeight > height ? (neighborHeight - height) * 2 : 0;
                        })
                        .sum();

                return Math.max(baseViewScore - blockedViewScore, 0);
            };

    // Bewertet die Aussicht einer Lösung
    public static Function<Map<Point, Integer>, Integer> evaluateView = solution ->
            solution.entrySet().stream()
                    .mapToInt(entry -> calculateViewScore.apply(entry.getKey()).apply(entry.getValue()).apply(solution))
                    .sum();

    // Bewertet die thermischen Eigenschaften einer Lösung
    public static Function<Map<Point, Integer>, Integer> evaluateThermalProperties = solution ->
            solution.entrySet().stream()
                    .mapToInt(entry -> calculateThermalScore.apply(entry.getKey()).apply(entry.getValue()).apply(solution))
                    .sum();

    // Hauptbewertungsfunktion, die beide Teilbewertungen summiert
    public static Function<Map<Point, Integer>, Integer> evaluateSolution = solution ->
            evaluateThermalProperties.apply(solution) + evaluateView.apply(solution);


    // Hilfsfunktion zur Berechnung der Manhattan-Distanz zwischen zwei Pointen
    private static int manhattanDistance(Point p1, Point p2) {
        return Math.abs(p1.x() - p2.x()) + Math.abs(p1.y() - p2.y());
    }
}
