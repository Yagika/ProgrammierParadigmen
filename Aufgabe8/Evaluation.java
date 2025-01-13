import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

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
        return 1;
    }

    private static int calculateViewScore(Point position, int height, Map<Point, Integer> solution) {
        //TODO Bewertungsfunktion für View
        return 1;
    }
}
