package gameobjects;

/**
 * Represents an exit in the game, allowing the player to move from one room to another.
 * 
 * <p>
 * Exits have a destination (next room), a description, and can be hidden or visible based on game logic.
 * </p>
 */
public class Exit extends GameObject {
    //The nextRoom indicates the room that the exit leads to.
    protected String nextRoom;

    //Constructor to initialize an Exit object.
    public Exit(String id, String name, String description, String nextRoom, boolean hidden) {
        super(id, name, description, hidden);  //Calls the parent class constructor.
        this.nextRoom = nextRoom;  //Sets the next room the exit leads to.
    }

    //Getter for the nextRoom attribute.
    public String getNextRoom() {
        return nextRoom;  //Returns the next room the exit leads to.
    }

    /**
     * Returns a string representation of the Exit object.
     * This includes the information inherited from the GameObject class (such as id, name, and description),
     * as well as the identifier of the next room.
     *
     * @return a string describing the exit, including its next room.
     */
    @Override
    public String toString() {
        return super.toString() + ", nextRoom=" + nextRoom;  //Combines the string from the GameObject class and next room information.
    }
}