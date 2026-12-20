
package smartcity;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class CityFileLoader {

    public static ArrayList<Location> loadLocations(String filePath)
            throws FileNotFoundException {

        ArrayList<Location> locations = new ArrayList<>();

        try (Scanner file = new Scanner(new File(filePath))) {

            int vertices = file.nextInt();
            int edges = file.nextInt();

            for (int i = 0; i < vertices; i++) {
                String name = file.next();
                char type = file.next().charAt(0);

                locations.add(new Location(name, type, i));
            }
        }

        return locations;
    }

    public static void loadRoads(String filePath, Graph graph)
            throws FileNotFoundException {

        try (Scanner file = new Scanner(new File(filePath))) {

            int vertices = file.nextInt();
            int edges = file.nextInt();

            for (int i = 0; i < vertices; i++) {
                file.next();
                file.next();
            }

            for (int i = 0; i < edges; i++) {
                String from = file.next();
                String to = file.next();
                double distance = file.nextDouble();

                int u = findIndex(graph.getLocations(), from);
                int v = findIndex(graph.getLocations(), to);

                if (u != -1 && v != -1) {
                    graph.addRoad(u, v, distance);
                }
            }
        }
    }

    private static int findIndex(ArrayList<Location> locations,
                                 String name) {

        for (Location location : locations) {
            if (location.getName().equalsIgnoreCase(name)) {
                return location.getIndex();
            }
        }

        return -1;
    }
}
