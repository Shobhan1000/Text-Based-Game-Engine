package gameobjects;

/**
 * Represents a feature in the game, which is a type of game object that can be part of a room or environment.
 * 
 * <p>
 * Features are typically static objects with a name, description, and visibility state, but they may
 * also serve as interactable elements in the game.
 * </p>
 */
public class Feature extends GameObject {
    //Constructor to initialize a Feature object.
    public Feature(String id, String name, String description, boolean hidden) {
        super(id, name, description, hidden);  //Calls the parent class constructor.
    }

    /**
     * Returns a string representation of the Feature object.
     * This calls the toString method of the GameObject class to get the basic information about the feature.
     *
     * @return a string describing the feature, including the id, name, description, and hidden status.
     */
    @Override
    public String toString() {
        return super.toString();  // Returns the string representation of the feature by using the toString method of the parent class (GameObject).
    }
}