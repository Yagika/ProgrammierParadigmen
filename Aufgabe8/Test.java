import java.util.*;


public class Test {
    //Achtung: hier wird die funktionale Programmierung verlassen!

    public static void main(String[] args) {
        int n = 1;  // Anzahl der Würfel
        int m = 3;  // Maximale Höhe der Würfel
        int k = 3;  // Anzahl der zurückzugebenden Lösungen

        List<Map<Point, Integer>> solutions = Algorithm.solve().apply(n).apply(m).apply(k);

        //TODO Bewertung dazu mit ausgeben.
        printSolutions(solutions, n, m, k);
    }


    public static void printSolutions(List<Map<Point, Integer>> solutions, int n, int m, int k) {
        solutions.forEach(solution -> {
            // Bestimme die maximalen Koordinaten für die Ausgabe
            int maxX = solution.keySet().stream().mapToInt(Point::x).max().orElse(0);
            int maxY = solution.keySet().stream().mapToInt(Point::y).max().orElse(0);

            int minX = solution.keySet().stream().mapToInt(Point::x).min().orElse(0);
            int minY = solution.keySet().stream().mapToInt(Point::y).min().orElse(0);

            // Erstelle ein Raster mit der maximalen Größe
            String[][] grid = new String[maxY - minY + 1][maxX - minX + 1];

            // Fülle das Raster mit Werten: "0" für leere Felder, andere Werte für Würfelhöhen
            for (int y = minY; y < maxY-minY; y++) {
                for (int x = minX; x < maxX-minX; x++) {
                    Point point = new Point(x, y);
                    grid[y-minY][x-minX] = solution.getOrDefault(point, 0) == 0 ? " " : getCubeSymbol(solution.get(point));
                }
            }

            // Ausgabe der Landkarte
            System.out.println("Für die Parameter n=" + n + ", m=" + m + ", k=" + k + " sind die folgenden Lösungen:");
            System.out.println("Landkarte:");
            Arrays.stream(grid).map(row -> String.join("", row)).forEach(System.out::println);
//            int thermalScore = Evaluation.evaluateThermalProperties(solution);
//            int viewScore = Evaluation.evaluateView(solution);
//            int totalScore = thermalScore + viewScore;
//
//            System.out.println("Thermal Score: " + thermalScore);
//            System.out.println("View Score: " + viewScore);
//            System.out.println("Gesamtbewertung: " + totalScore);

            System.out.println("-----------");
        });
    }

    private static String getCubeSymbol(int height) {
        if (height <= 9) {
            return String.valueOf(height);  // Ziffern für Höhen <= 9
        } else {
            return String.valueOf((char) ('A' + height - 10));  // Buchstaben für Höhen > 9
        }
    }
}
