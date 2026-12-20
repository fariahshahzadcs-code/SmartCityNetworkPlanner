
package smartcity;

public class Location {

    private String name;
    private char type;
    private int index;

    public Location(String name, char type, int index) {
        this.name = name;
        this.type = type;
        this.index = index;
    }

    public String getName() {
        return name;
    }

    public char getType() {
        return type;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public void displayDetails() {
        System.out.println("Location Name: " + name);
        System.out.println("Location Type: " +
                (type == 'H' ? "Hospital" : "Normal"));
        System.out.println("Graph Index: " + index);
    }
}

