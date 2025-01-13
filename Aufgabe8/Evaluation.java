import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.awt.Point;

public class Evaluation {

    public static Function<Map<Point, Integer>, Integer> evaluateSolution = solution -> {
        return evaluateThermalProperties(solution) + evaluateView(solution);
    };

    public static int evaluateThermalProperties(Map<Point, Integer> solution) {
        return solution.entrySet().stream()
                .mapToInt(entry -> calculateThermalScore(entry.getKey(), entry.getValue(), solution))
                .sum();  // Summiert alle individuellen Scores der Würfel
    }

    public static int evaluateView(Map<Point, Integer> solution) {
        return solution.entrySet().stream()
                .mapToInt(entry -> calculateViewScore(entry.getKey(), entry.getValue(), solution))
                .sum();  // Summiert alle individuellen Scores der Würfel
    }

    private static int calculateThermalScore(Point position, int height, Map<Point, Integer> solution) {
        //TODO: Bewertungsfunktion für thermische Eigenschaften
        return solution.keySet().stream()
                .filter(neighbor -> position.distance(neighbor) <= 1)
                .mapToInt(neighbor -> {
                    int neighborHeight = solution.get(neighbor);
                    return Math.abs(neighborHeight - height) <= 1 ? 2 : 1;
                })
                .sum();
    }

    private static int calculateViewScore(Point position, int height, Map<Point, Integer> solution) {
        //TODO Bewertungsfunktion für View
        int baseViewScore = height * 3;

        int blockedViewScore = solution.keySet().stream()
                .filter(neighbor -> position.distance(neighbor) <= 2)
                .mapToInt(neighbor -> {
                    int neighborHeight = solution.get(neighbor);
                    return neighborHeight > height ? (neighborHeight - height) * 2 : 0;
                })
                .sum();

        return Math.max(baseViewScore - blockedViewScore, 0);
    }
}
