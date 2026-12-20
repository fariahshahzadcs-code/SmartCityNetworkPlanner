
package smartcity;

import java.util.*;

public class NetworkAlgorithms {

    public static void BFS(Graph graph, int start) {
        ArrayList<ArrayList<Integer>> adj = graph.getAdjList();
        boolean[] visited = new boolean[adj.size()];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        System.out.print("BFS Traversal: ");

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(graph.getLocations().get(current).getName() + " ");

            for (int neighbor : adj.get(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }

        System.out.println();
    }

    public static void DFS(Graph graph, int start) {
        boolean[] visited = new boolean[graph.getNumberOfLocations()];

        System.out.print("DFS Traversal: ");
        dfsHelper(graph, start, visited);
        System.out.println();
    }

    private static void dfsHelper(Graph graph, int current,
                                  boolean[] visited) {
        visited[current] = true;

        System.out.print(graph.getLocations().get(current).getName() + " ");

        for (int neighbor : graph.getAdjList().get(current)) {
            if (!visited[neighbor]) {
                dfsHelper(graph, neighbor, visited);
            }
        }
    }

    public static void checkConnectivity(Graph graph) {
        int n = graph.getNumberOfLocations();
        boolean[] visited = new boolean[n];
        int components = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                components++;
                System.out.print("Component " + components + ": ");
                printComponent(graph, i, visited);
                System.out.println();
            }
        }

        if (components == 1) {
            System.out.println("The graph is connected.");
        } else {
            System.out.println("The graph is disconnected.");
            System.out.println("Total components: " + components);
        }
    }

    private static void printComponent(Graph graph, int current,
                                       boolean[] visited) {
        visited[current] = true;
        System.out.print(graph.getLocations().get(current).getName() + " ");

        for (int neighbor : graph.getAdjList().get(current)) {
            if (!visited[neighbor]) {
                printComponent(graph, neighbor, visited);
            }
        }
    }

    public static void fewestRoads(Graph graph, int start, int end) {
        int n = graph.getNumberOfLocations();
        int[] parent = new int[n];
        Arrays.fill(parent, -1);

        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();

            if (current == end) {
                break;
            }

            for (int neighbor : graph.getAdjList().get(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    parent[neighbor] = current;
                    queue.add(neighbor);
                }
            }
        }

        if (!visited[end]) {
            System.out.println("No route exists between these locations.");
            return;
        }

        ArrayList<Integer> path = new ArrayList<>();

        for (int at = end; at != -1; at = parent[at]) {
            path.add(at);
        }

        Collections.reverse(path);

        System.out.println("Route with fewest roads:");

        for (int i = 0; i < path.size(); i++) {
            System.out.print(graph.getLocations().get(path.get(i)).getName());

            if (i < path.size() - 1) {
                System.out.print(" -> ");
            }
        }

        System.out.println();
        System.out.println("Number of roads: " + (path.size() - 1));
    }
}
