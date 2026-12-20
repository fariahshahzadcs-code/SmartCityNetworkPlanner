
package smartcity;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);
    static Graph graph;
    static HashTable hashTable;

    public static void main(String[] args) {

        String filePath = "data/city.txt";

        try {
            ArrayList<Location> locations =
                    CityFileLoader.loadLocations(filePath);

            graph = new Graph(locations);
            hashTable = new HashTable(20);

            for (Location location : locations) {
                hashTable.add(location);
            }

            CityFileLoader.loadRoads(filePath, graph);

            System.out.println("\nCity data loaded successfully!");
            System.out.println("Locations: " + graph.getNumberOfLocations());
            System.out.println("Roads: " + graph.getNumberOfRoads());

            mainMenu();

        } catch (FileNotFoundException e) {
            System.out.println("Error: city.txt file not found!");
            System.out.println("Please check the data folder.");
        }
    }

    private static void mainMenu() {

        int choice;

        do {
            System.out.println("\n====================================");
            System.out.println("     SMART CITY NETWORK PLANNER");
            System.out.println("====================================");
            System.out.println("1. Location Directory (Hashing)");
            System.out.println("2. City Map (Graph)");
            System.out.println("3. Network Check (BFS & DFS)");
            System.out.println("4. Fibre Network Planner");
            System.out.println("5. Emergency Dispatch (Dijkstra)");
            System.out.println("6. Fire Station Planner (Floyd-Warshall)");
            System.out.println("0. Exit");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    locationMenu();
                    break;

                case 2:
                    cityMapMenu();
                    break;

                case 3:
                    networkMenu();
                    break;

                case 4:
                    fibreMenu();
                    break;

                case 5:
                    emergencyMenu();
                    break;

                case 6:
                    fireStationMenu();
                    break;

                case 0:
                    System.out.println(
                            "Thank you for using Smart City Network Planner!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    // MODULE 1: LOCATION DIRECTORY

    private static void locationMenu() {

        System.out.println("\n===== LOCATION DIRECTORY =====");
        System.out.println("1. Search Location");
        System.out.println("2. Display Hash Table");
        System.out.println("3. Display Location Details and Connected Roads");
        System.out.println("4. Add Location");
        System.out.println("5. Delete Location");

        int choice = readInt("Enter choice: ");

        switch (choice) {

            case 1:
            case 3: {

                String name = readText("Enter location name: ");
                Location location = hashTable.search(name);

                if (location == null) {
                    System.out.println("Location not found!");
                    break;
                }

                location.displayDetails();

                if (choice == 3) {

                    int index = location.getIndex();

                    ArrayList<Integer> neighbors =
                            graph.getAdjList().get(index);

                    System.out.println("Connected Roads:");

                    if (neighbors.isEmpty()) {
                        System.out.println("No connected roads.");
                    }

                    for (int neighbor : neighbors) {

                        double distance =
                                graph.getMatrix()[index][neighbor];

                        System.out.println(
                                graph.getLocations().get(neighbor).getName()
                                + " | Distance: " + distance);
                    }
                }

                break;
            }

            case 2:
                hashTable.display();
                break;

            case 4: {

                String name = readText("Enter new location name: ");

                String typeInput = readText(
                        "Enter type (H for Hospital, N for Normal): ");

                if (typeInput.length() != 1) {
                    System.out.println("Invalid location type!");
                    break;
                }

                char type = Character.toUpperCase(
                        typeInput.charAt(0));

                if (type != 'H' && type != 'N') {
                    System.out.println("Enter H or N only!");
                    break;
                }

                boolean added = graph.addLocation(name, type);

                if (added) {

                    Location newLocation =
                            graph.getLocations().get(
                                    graph.getNumberOfLocations() - 1);

                    hashTable.add(newLocation);
                }

                break;
            }

            case 5: {

                String name = readText(
                        "Enter location name to delete: ");

                Location location = hashTable.search(name);

                if (location == null) {
                    System.out.println("Location not found!");
                    break;
                }

                int index = location.getIndex();

                boolean deleted = graph.removeLocation(index);

                if (deleted) {
                    hashTable.delete(name);
                    System.out.println("Location deleted successfully!");
                }

                break;
            }

            default:
                System.out.println("Invalid choice!");
        }
    }

    // MODULE 2: CITY MAP

    private static void cityMapMenu() {

        System.out.println("\n===== CITY MAP =====");
        System.out.println("1. Display Adjacency List");
        System.out.println("2. Display Adjacency Matrix");
        System.out.println("3. Add Road");
        System.out.println("4. Remove Road");
        System.out.println("5. Display Location and Road Count");
        System.out.println("6. Find Busiest Junction");

        int choice = readInt("Enter choice: ");

        switch (choice) {

            case 1:
                graph.displayAdjacencyList();
                break;

            case 2:
                graph.displayAdjacencyMatrix();
                break;

            case 3: {

                int u = findLocation(
                        readText("Enter first location: "));

                int v = findLocation(
                        readText("Enter second location: "));

                if (u == -1 || v == -1) {
                    System.out.println("Location not found!");
                    break;
                }

                double distance =
                        readDouble("Enter road distance: ");

                graph.addRoad(u, v, distance);
                break;
            }

            case 4: {

                int u = findLocation(
                        readText("Enter first location: "));

                int v = findLocation(
                        readText("Enter second location: "));

                if (u == -1 || v == -1) {
                    System.out.println("Location not found!");
                    break;
                }

                graph.removeRoad(u, v);
                break;
            }

            case 5:

                System.out.println("Total Locations: "
                        + graph.getNumberOfLocations());

                System.out.println("Total Roads: "
                        + graph.getNumberOfRoads());

                break;

            case 6:
                graph.findBusiestJunction();
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    // MODULE 3: NETWORK CHECK

    private static void networkMenu() {

        System.out.println("\n===== NETWORK CHECK =====");
        System.out.println("1. BFS Traversal");
        System.out.println("2. DFS Traversal");
        System.out.println("3. Check Graph Connectivity");
        System.out.println("4. Find Route with Fewest Roads");

        int choice = readInt("Enter choice: ");

        switch (choice) {

            case 1:
            case 2: {

                int start = findLocation(
                        readText("Enter starting location: "));

                if (start == -1) {
                    System.out.println("Location not found!");
                    break;
                }

                if (choice == 1) {
                    NetworkAlgorithms.BFS(graph, start);
                } else {
                    NetworkAlgorithms.DFS(graph, start);
                }

                break;
            }

            case 3:
                NetworkAlgorithms.checkConnectivity(graph);
                break;

            case 4: {

                int start = findLocation(
                        readText("Enter starting location: "));

                int end = findLocation(
                        readText("Enter destination: "));

                if (start == -1 || end == -1) {
                    System.out.println("Location not found!");
                    break;
                }

                NetworkAlgorithms.fewestRoads(
                        graph, start, end);

                break;
            }

            default:
                System.out.println("Invalid choice!");
        }
    }

    // MODULE 4: FIBRE NETWORK PLANNER

    private static void fibreMenu() {

        System.out.println("\n===== FIBRE NETWORK PLANNER =====");
        System.out.println("1. Kruskal Algorithm");
        System.out.println("2. Prim Algorithm");

        int choice = readInt("Enter choice: ");

        if (choice == 1) {

            MSTAlgorithms.kruskal(graph);

        } else if (choice == 2) {

            int start = findLocation(
                    readText("Enter central office location: "));

            if (start == -1) {
                System.out.println("Location not found!");
                return;
            }

            MSTAlgorithms.prim(graph, start);

        } else {
            System.out.println("Invalid choice!");
        }
    }

    // MODULE 5: EMERGENCY DISPATCH

    private static void emergencyMenu() {

        System.out.println("\n===== EMERGENCY DISPATCH =====");
        System.out.println("1. Find Nearest Hospital");
        System.out.println("2. Find Shortest Route");
        System.out.println("3. Close Road and Recalculate Route");

        int choice = readInt("Enter choice: ");

        switch (choice) {

            case 1: {

                int start = findLocation(
                        readText("Enter emergency location: "));

                if (start == -1) {
                    System.out.println("Location not found!");
                    break;
                }

                EmergencyAlgorithms.nearestHospital(
                        graph, start);

                break;
            }

            case 2: {

                int start = findLocation(
                        readText("Enter starting location: "));

                int end = findLocation(
                        readText("Enter destination: "));

                if (start == -1 || end == -1) {
                    System.out.println("Location not found!");
                    break;
                }

                EmergencyAlgorithms.shortestRoute(
                        graph, start, end);

                break;
            }

            case 3: {

                int start = findLocation(
                        readText("Enter starting location: "));

                int end = findLocation(
                        readText("Enter destination: "));

                int roadU = findLocation(
                        readText("Enter first road location: "));

                int roadV = findLocation(
                        readText("Enter second road location: "));

                if (start == -1 || end == -1
                        || roadU == -1 || roadV == -1) {

                    System.out.println("Location not found!");
                    break;
                }

                EmergencyAlgorithms.closeRoadAndRecalculate(
                        graph, start, end, roadU, roadV);

                break;
            }

            default:
                System.out.println("Invalid choice!");
        }
    }

    // MODULE 6: FIRE STATION PLANNER

    private static void fireStationMenu() {

        System.out.println("\n===== FIRE STATION PLANNER =====");
        System.out.println("1. Display All-Pairs Distance Table");
        System.out.println("2. Find Shortest Path");
        System.out.println("3. Recommend Fire Station Location");

        int choice = readInt("Enter choice: ");

        switch (choice) {

            case 1:
                FireStationPlanner.displayDistanceTable(graph);
                break;

            case 2: {

                int start = findLocation(
                        readText("Enter starting location: "));

                int end = findLocation(
                        readText("Enter destination: "));

                if (start == -1 || end == -1) {
                    System.out.println("Location not found!");
                    break;
                }

                FireStationPlanner.shortestPath(
                        graph, start, end);

                break;
            }

            case 3:
                FireStationPlanner.recommendFireStation(graph);
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    // FIND LOCATION INDEX

    private static int findLocation(String name) {

        for (Location location : graph.getLocations()) {

            if (location.getName().equalsIgnoreCase(name)) {
                return location.getIndex();
            }
        }

        return -1;
    }

    // READ INTEGER INPUT

    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {

                int value = Integer.parseInt(
                        input.nextLine().trim());

                return value;

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
            }
        }
    }

    // READ DOUBLE INPUT

    private static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            try {

                double value = Double.parseDouble(
                        input.nextLine().trim());

                return value;

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid distance.");
            }
        }
    }

    // READ TEXT INPUT

    private static String readText(String message) {

        System.out.print(message);

        return input.nextLine().trim();
    }
}
