package app.floyd;

public class Room {

    final String name;
    Room next;

    public Room(String name) {
        this.name = name;
    }

    //------------------------------------------------------------------------------------------------------------------

    @Override
    public String toString() {
        return name;
    }
}