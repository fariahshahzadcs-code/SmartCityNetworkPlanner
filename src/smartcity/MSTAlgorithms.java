

package smartcity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MSTAlgorithms {

    private static ArrayList<Edge> getEdges(Graph graph) {

        ArrayList<Edge> edges = new ArrayList<>();
        double[][] matrix = graph.getMatrix();

        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix.length; j++) {

                if (matrix[i][j] > 0) {
                    edges.add(new Edge(i, j, matrix[i][j]));
                }
            }
        }

        return edges;
    }

    private static String locationName(Graph graph, int index) {
        return graph.getLocations().get(index).getName();
    }

    // KRUSKAL ALGORITHM
    public static void kruskal(Graph graph) {

        ArrayList<Edge> edges = getEdges(graph);

        Collections.sort(edges,
                Comparator.comparingDouble(Edge::getWeight));

        DisjointSet ds =
                new DisjointSet(graph.getNumberOfLocations());

        double total = 0;
        int accepted = 0;

        System.out.println("\n===== KRUSKAL ALGORITHM =====");

        // Process every edge so every road gets a result
        for (Edge edge : edges) {

            int u = edge.getSource();
            int v = edge.getDestination();

            if (ds.union(u, v)) {

                System.out.println("ACCEPTED: " +
                        locationName(graph, u) + " - " +
                        locationName(graph, v) +
                        " | Distance: " + edge.getWeight() +
                        " | Reason: Connects two different components.");

                total += edge.getWeight();
                accepted++;

            } else {

                System.out.println("REJECTED: " +
                        locationName(graph, u) + " - " +
                        locationName(graph, v) +
                        " | Distance: " + edge.getWeight() +
                        " | Reason: Would create a cycle.");
            }
        }

        if (accepted == graph.getNumberOfLocations() - 1) {

            System.out.println("Kruskal MST Total Distance: " + total);

        } else {

            System.out.println(
                    "MST cannot be formed because the graph is disconnected.");
        }
    }

    // PRIM ALGORITHM SUPPORT
    private static class HeapNode {

        int vertex;
        double distance;

        HeapNode(int vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
    }

    // CUSTOM WEIGHTED MIN HEAP
    private static class WeightedMinHeap {

        private ArrayList<HeapNode> heap = new ArrayList<>();

        boolean isEmpty() {
            return heap.isEmpty();
        }

        void insert(int vertex, double distance) {

            heap.add(new HeapNode(vertex, distance));

            int i = heap.size() - 1;

            while (i > 0) {

                int parent = (i - 1) / 2;

                if (heap.get(i).distance <
                        heap.get(parent).distance) {

                    Collections.swap(heap, i, parent);
                    i = parent;

                } else {
                    break;
                }
            }
        }

        HeapNode extractMin() {

            if (heap.isEmpty()) {
                return null;
            }

            HeapNode minimum = heap.get(0);
            HeapNode last = heap.remove(heap.size() - 1);

            if (!heap.isEmpty()) {

                heap.set(0, last);

                int i = 0;

                while (true) {

                    int left = 2 * i + 1;
                    int right = 2 * i + 2;
                    int smallest = i;

                    if (left < heap.size() &&
                            heap.get(left).distance <
                            heap.get(smallest).distance) {

                        smallest = left;
                    }

                    if (right < heap.size() &&
                            heap.get(right).distance <
                            heap.get(smallest).distance) {

                        smallest = right;
                    }

                    if (smallest == i) {
                        break;
                    }

                    Collections.swap(heap, i, smallest);
                    i = smallest;
                }
            }

            return minimum;
        }
    }

    // PRIM ALGORITHM
    public static void prim(Graph graph, int start) {

        int n = graph.getNumberOfLocations();
        double[][] matrix = graph.getMatrix();

        if (start < 0 || start >= n) {
            System.out.println("Invalid starting location!");
            return;
        }

        boolean[] visited = new boolean[n];

        WeightedMinHeap heap = new WeightedMinHeap();

        heap.insert(start, 0);

        double total = 0;
        int accepted = 0;

        System.out.println("\n===== PRIM ALGORITHM =====");

        while (!heap.isEmpty() && accepted < n) {

            HeapNode current = heap.extractMin();

            int u = current.vertex;

            if (visited[u]) {
                continue;
            }

            visited[u] = true;
            total += current.distance;

            if (current.distance == 0) {

                System.out.println("Starting location: " +
                        locationName(graph, u));

            } else {

                System.out.println("ACCEPTED: " +
                        locationName(graph, u) +
                        " | Distance: " + current.distance);
            }

            accepted++;

            for (int v = 0; v < n; v++) {

                if (matrix[u][v] > 0 && !visited[v]) {
                    heap.insert(v, matrix[u][v]);
                }
            }
        }

        if (accepted == n) {

            System.out.println("Prim MST Total Distance: " + total);

        } else {

            System.out.println(
                    "MST cannot be formed because the graph is disconnected.");
        }
    }
}
