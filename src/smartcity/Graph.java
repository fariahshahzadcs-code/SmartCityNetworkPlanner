
package smartcity;

import java.util.ArrayList;

public class Graph {

    private int vertices;
    private ArrayList<Location> locations;
    private double[][] matrix;
    private ArrayList<ArrayList<Integer>> adjList;

    public Graph(ArrayList<Location> locations) {

        this.locations = locations;
        this.vertices = locations.size();

        matrix = new double[vertices][vertices];
        adjList = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    // Add a road between two locations
    public boolean addRoad(int u, int v, double distance) {

        if (u < 0 || v < 0 || u >= vertices || v >= vertices
                || u == v || distance <= 0) {
            System.out.println("Invalid road details!");
            return false;
        }

        if (matrix[u][v] > 0) {
            System.out.println("Road already exists!");
            return false;
        }

        matrix[u][v] = distance;
        matrix[v][u] = distance;

        adjList.get(u).add(v);
        adjList.get(v).add(u);

        System.out.println("Road added successfully!");
        return true;
    }

    // Remove a road
    public boolean removeRoad(int u, int v) {

        if (u < 0 || v < 0 || u >= vertices || v >= vertices) {
            System.out.println("Invalid location index!");
            return false;
        }

        if (matrix[u][v] == 0) {
            System.out.println("Road does not exist!");
            return false;
        }

        matrix[u][v] = 0;
        matrix[v][u] = 0;

        adjList.get(u).remove(Integer.valueOf(v));
        adjList.get(v).remove(Integer.valueOf(u));

        System.out.println("Road removed successfully!");
        return true;
    }

    // Display adjacency list
    public void displayAdjacencyList() {

        System.out.println("\n===== ADJACENCY LIST =====");

        for (int i = 0; i < vertices; i++) {

            System.out.print(locations.get(i).getName() + " -> ");

            for (int neighbor : adjList.get(i)) {
                System.out.print(
                        locations.get(neighbor).getName()
                        + " (" + matrix[i][neighbor] + ")  ");
            }

            System.out.println();
        }
    }

    // Display adjacency matrix
    public void displayAdjacencyMatrix() {

        System.out.println("\n===== ADJACENCY MATRIX =====");

        System.out.printf("%-20s", "");

        for (Location location : locations) {
            System.out.printf("%-20s", location.getName());
        }

        System.out.println();

        for (int i = 0; i < vertices; i++) {

            System.out.printf("%-20s", locations.get(i).getName());

            for (int j = 0; j < vertices; j++) {
                System.out.printf("%-20.1f", matrix[i][j]);
            }

            System.out.println();
        }
    }

    // Get total locations
    public int getNumberOfLocations() {
        return vertices;
    }

    // Get total roads
    public int getNumberOfRoads() {

        int roads = 0;

        for (int i = 0; i < vertices; i++) {
            for (int j = i + 1; j < vertices; j++) {

                if (matrix[i][j] > 0) {
                    roads++;
                }
            }
        }

        return roads;
    }

    // Find busiest junction
    public void findBusiestJunction() {

        if (vertices == 0) {
            System.out.println("No locations available!");
            return;
        }

        int busiest = 0;
        int maximumRoads = 0;

        for (int i = 0; i < vertices; i++) {

            int roadCount = adjList.get(i).size();

            if (roadCount > maximumRoads) {
                maximumRoads = roadCount;
                busiest = i;
            }
        }

        System.out.println("Busiest Junction: "
                + locations.get(busiest).getName());

        System.out.println("Connected Roads: " + maximumRoads);
    }

    // Add a new location
    public boolean addLocation(String name, char type) {

        if (name == null || name.trim().isEmpty()
                || (type != 'H' && type != 'N')) {
            System.out.println("Invalid location details!");
            return false;
        }

        for (Location location : locations) {

            if (location.getName().equalsIgnoreCase(name.trim())) {
                System.out.println("Location already exists!");
                return false;
            }
        }

        int oldSize = vertices;

        locations.add(new Location(name.trim(), type, oldSize));
        vertices++;

        double[][] newMatrix = new double[vertices][vertices];

        for (int i = 0; i < oldSize; i++) {
            for (int j = 0; j < oldSize; j++) {
                newMatrix[i][j] = matrix[i][j];
            }
        }

        matrix = newMatrix;
        adjList.add(new ArrayList<>());

        System.out.println("Location added to graph successfully!");
        return true;
    }

    // Remove a location
    public boolean removeLocation(int index) {

        if (index < 0 || index >= vertices) {
            System.out.println("Invalid location index!");
            return false;
        }

        locations.remove(index);
        vertices--;

        for (int i = 0; i < vertices; i++) {
            locations.get(i).setIndex(i);
        }

        double[][] newMatrix = new double[vertices][vertices];

        ArrayList<ArrayList<Integer>> newAdjList =
                new ArrayList<>();

        for (int i = 0; i < vertices; i++) {

            newAdjList.add(new ArrayList<>());

            for (int j = 0; j < vertices; j++) {

                int oldI = (i < index) ? i : i + 1;
                int oldJ = (j < index) ? j : j + 1;

                newMatrix[i][j] = matrix[oldI][oldJ];

                if (newMatrix[i][j] > 0) {
                    newAdjList.get(i).add(j);
                }
            }
        }

        matrix = newMatrix;
        adjList = newAdjList;

        System.out.println("Location deleted from graph successfully!");
        return true;
    }

    // Get locations
    public ArrayList<Location> getLocations() {
        return locations;
    }

    // Get adjacency list
    public ArrayList<ArrayList<Integer>> getAdjList() {
        return adjList;
    }

    // Get adjacency matrix
    public double[][] getMatrix() {
        return matrix;
    }
}
