
package smartcity;

import java.util.Arrays;

public class FireStationPlanner {

    private static final double INF = Double.POSITIVE_INFINITY;

    private static class FloydResult {
        double[][] distance;
        int[][] next;

        FloydResult(double[][] distance, int[][] next) {
            this.distance = distance;
            this.next = next;
        }
    }

    private static FloydResult calculate(Graph graph) {
        int n = graph.getNumberOfLocations();
        double[][] matrix = graph.getMatrix();

        double[][] distance = new double[n][n];
        int[][] next = new int[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(distance[i], INF);
            Arrays.fill(next[i], -1);

            distance[i][i] = 0;
            next[i][i] = i;

            for (int j = 0; j < n; j++) {
                if (matrix[i][j] > 0) {
                    distance[i][j] = matrix[i][j];
                    next[i][j] = j;
                }
            }
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    if (distance[i][k] != INF &&
                            distance[k][j] != INF &&
                            distance[i][k] + distance[k][j]
                            < distance[i][j]) {

                        distance[i][j] =
                                distance[i][k] + distance[k][j];

                        next[i][j] = next[i][k];
                    }
                }
            }
        }

        return new FloydResult(distance, next);
    }

    public static void displayDistanceTable(Graph graph) {
        FloydResult result = calculate(graph);
        int n = graph.getNumberOfLocations();

        System.out.println("\n===== ALL-PAIRS SHORTEST DISTANCES =====");

        System.out.printf("%18s", "");

        for (int i = 0; i < n; i++) {
            System.out.printf("%18s",
                    graph.getLocations().get(i).getName());
        }

        System.out.println();

        for (int i = 0; i < n; i++) {
            System.out.printf("%18s",
                    graph.getLocations().get(i).getName());

            for (int j = 0; j < n; j++) {
                if (result.distance[i][j] == INF) {
                    System.out.printf("%18s", "INF");
                } else {
                    System.out.printf("%18.2f",
                            result.distance[i][j]);
                }
            }

            System.out.println();
        }
    }

    public static void shortestPath(Graph graph, int start, int end) {
        FloydResult result = calculate(graph);

        System.out.println("\n===== SHORTEST PATH =====");

        if (result.next[start][end] == -1) {
            System.out.println("No path exists between these locations.");
            return;
        }

        System.out.println("Distance: " + result.distance[start][end]);

        System.out.print("Path: ");

        int current = start;

        while (current != end) {
            System.out.print(
                    graph.getLocations().get(current).getName() + " -> ");

            current = result.next[current][end];
        }

        System.out.println(
                graph.getLocations().get(end).getName());
    }

    public static void recommendFireStation(Graph graph) {
        FloydResult result = calculate(graph);
        int n = graph.getNumberOfLocations();

        int bestLocation = -1;
        double minimumMaximumDistance = INF;

        for (int i = 0; i < n; i++) {
            double maximumDistance = 0;

            for (int j = 0; j < n; j++) {
                if (result.distance[i][j] == INF) {
                    maximumDistance = INF;
                    break;
                }

                maximumDistance = Math.max(
                        maximumDistance, result.distance[i][j]);
            }

            if (maximumDistance < minimumMaximumDistance) {
                minimumMaximumDistance = maximumDistance;
                bestLocation = i;
            }
        }

        System.out.println("\n===== FIRE STATION RECOMMENDATION =====");

        if (bestLocation == -1) {
            System.out.println(
                    "No single location can reach every location.");
            return;
        }

        System.out.println("Recommended Location: " +
                graph.getLocations().get(bestLocation).getName());

        System.out.println("Maximum Distance: " +
                minimumMaximumDistance);
    }
}
