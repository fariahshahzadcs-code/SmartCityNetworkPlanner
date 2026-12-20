
package smartcity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Arrays;

public class EmergencyAlgorithms {

    private static class Result {
        double[] distance;
        int[] parent;

        Result(double[] distance, int[] parent) {
            this.distance = distance;
            this.parent = parent;
        }
    }

    private static Result dijkstra(Graph graph, int start) {
        int n = graph.getNumberOfLocations();
        double[][] matrix = graph.getMatrix();

        double[] distance = new double[n];
        int[] parent = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(distance, Double.POSITIVE_INFINITY);
        Arrays.fill(parent, -1);

        distance[start] = 0;

        for (int count = 0; count < n; count++) {
            int u = -1;
            double minimum = Double.POSITIVE_INFINITY;

            for (int i = 0; i < n; i++) {
                if (!visited[i] && distance[i] < minimum) {
                    minimum = distance[i];
                    u = i;
                }
            }

            if (u == -1) {
                break;
            }

            visited[u] = true;

            for (int v = 0; v < n; v++) {
                if (!visited[v] && matrix[u][v] > 0
                        && distance[u] + matrix[u][v] < distance[v]) {

                    distance[v] = distance[u] + matrix[u][v];
                    parent[v] = u;
                }
            }
        }

        return new Result(distance, parent);
    }

    private static void printRoute(Graph graph, int[] parent,
                                   int start, int end) {
        ArrayList<Integer> path = new ArrayList<>();

        for (int current = end; current != -1;
             current = parent[current]) {
            path.add(current);
        }

        Collections.reverse(path);

        if (path.get(0) != start) {
            System.out.println("No route available.");
            return;
        }

        for (int i = 0; i < path.size(); i++) {
            System.out.print(
                    graph.getLocations().get(path.get(i)).getName());

            if (i < path.size() - 1) {
                System.out.print(" -> ");
            }
        }

        System.out.println();
    }

    public static void nearestHospital(Graph graph, int start) {
        Result result = dijkstra(graph, start);

        int nearest = -1;
        double minimum = Double.POSITIVE_INFINITY;

        for (int i = 0; i < graph.getNumberOfLocations(); i++) {
            if (graph.getLocations().get(i).getType() == 'H'
                    && result.distance[i] < minimum) {
                minimum = result.distance[i];
                nearest = i;
            }
        }

        System.out.println("\n===== NEAREST HOSPITAL =====");

        if (nearest == -1) {
            System.out.println("No reachable hospital found.");
            return;
        }

        System.out.println("Nearest Hospital: " +
                graph.getLocations().get(nearest).getName());

        System.out.println("Distance: " + minimum);

        System.out.print("Route: ");
        printRoute(graph, result.parent, start, nearest);
    }

    public static void shortestRoute(Graph graph, int start, int end) {
        Result result = dijkstra(graph, start);

        System.out.println("\n===== SHORTEST ROUTE =====");

        if (Double.isInfinite(result.distance[end])) {
            System.out.println("Destination is unreachable.");
            return;
        }

        System.out.println("Shortest Distance: " + result.distance[end]);

        System.out.print("Route: ");
        printRoute(graph, result.parent, start, end);
    }

    public static void closeRoadAndRecalculate(Graph graph,
                                                int start, int end,
                                                int roadU, int roadV) {

        Result oldResult = dijkstra(graph, start);
        double oldDistance = oldResult.distance[end];

        if (graph.getMatrix()[roadU][roadV] == 0) {
            System.out.println("The selected road does not exist.");
            return;
        }

        System.out.println("\n===== CLOSING ROAD =====");

        System.out.println("Original Distance: " + oldDistance);

        graph.removeRoad(roadU, roadV);

        Result newResult = dijkstra(graph, start);

        if (Double.isInfinite(newResult.distance[end])) {
            System.out.println("Destination is now unreachable.");
            return;
        }

        System.out.println("New Distance: " + newResult.distance[end]);

        System.out.println("Distance Increase: " +
                (newResult.distance[end] - oldDistance));

        System.out.print("New Route: ");
        printRoute(graph, newResult.parent, start, end);
    }
}
