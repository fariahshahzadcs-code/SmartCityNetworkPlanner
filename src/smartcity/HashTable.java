
package smartcity;

import java.util.LinkedList;
import java.util.Iterator;

public class HashTable {

    private LinkedList<Location>[] table;
    private int capacity;
    private int size;
    private int collisions;

    @SuppressWarnings("unchecked")
    public HashTable(int capacity) {
        this.capacity = capacity;
        table = new LinkedList[capacity];

        for (int i = 0; i < capacity; i++) {
            table[i] = new LinkedList<>();
        }

        size = 0;
        collisions = 0;
    }

    private int hashFunction(String key) {
        int hash = 0;

        for (int i = 0; i < key.length(); i++) {
            hash = (hash * 31 + key.charAt(i)) % capacity;
        }

        return Math.abs(hash);
    }

    public boolean add(Location location) {
        int index = hashFunction(location.getName());

        for (Location item : table[index]) {
            if (item.getName().equalsIgnoreCase(location.getName())) {
                System.out.println("Location already exists!");
                return false;
            }
        }

        if (!table[index].isEmpty()) {
            collisions++;
        }

        table[index].add(location);
        size++;

        System.out.println("Location added successfully!");
        return true;
    }

    public Location search(String name) {
        int index = hashFunction(name);

        for (Location item : table[index]) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }

        return null;
    }

    public boolean delete(String name) {
        int index = hashFunction(name);
        Iterator<Location> iterator = table[index].iterator();

        while (iterator.hasNext()) {
            Location item = iterator.next();

            if (item.getName().equalsIgnoreCase(name)) {
                iterator.remove();
                size--;
                recalculateCollisions();
                return true;
            }
        }

        return false;
    }

    private void recalculateCollisions() {
        collisions = 0;

        for (int i = 0; i < capacity; i++) {
            if (table[i].size() > 1) {
                collisions += table[i].size() - 1;
            }
        }
    }

    public void display() {
        System.out.println("\n===== HASH TABLE =====");

        for (int i = 0; i < capacity; i++) {
            System.out.print("Bucket " + i + ": ");

            for (Location item : table[i]) {
                System.out.print(item.getName() + " ");
            }

            System.out.println();
        }

        System.out.println("Total Locations: " + size);
        System.out.println("Collisions: " + collisions);
        System.out.println("Load Factor: " + (double) size / capacity);
    }
}
