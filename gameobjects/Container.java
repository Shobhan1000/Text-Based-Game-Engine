package gameobjects;

/**
 * Represents a conatiner in the game, which is a type of feature that may contain items
 * or serve as an interactable object within a room.
 * 
 * <p>
 * Conatiner can have a name, description, and visibility state, which determines if they
 * are initially hidden or visible to the player.
 * </p>
 */
public class Container extends Feature {

    //Constructor to initializes a container with the given id, name, description, and hidden status.
    public Container(String id, String name, String description, boolean hidden) {
        super(id, name, description, hidden);  //Calls the parent class constructor to initialize the feature properties.
    }

    //Retrieves the name of the container.
    @Override
    public String getName() {
        return name;  //Returns the name of the container
    }

    /**
     * Returns a string representation of the container, including its id, name, description, and hidden status.
     *
     * @return A formatted string containing the container's details.
     */
    @Override
    public String toString() {
        //Returns a string that represents the container's id, name, description, and hidden status.
        return "Container {" +
                "id='" + getId() + '\'' +  //Retrieves and displays the container's id.
                ", name='" + getName() + '\'' +  //Retrieves and displays the container's name.
                ", description='" + getDescription() + '\'' +  //Retrieves and displays the container's description.
                ", hidden=" + getHidden() +  //Retrieves and displays the container's hidden status.
                '}';
    }
}