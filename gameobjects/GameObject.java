package gameobjects;

/**
 * Represents a generic game object that can be part of the game world.
 * 
 * <p>
 * Game objects have a name, description, unique identifier, and visibility state.
 * This abstract class serves as a base for more specific types of game objects.
 * </p>
 */
public abstract class GameObject {
    protected String description; //The description of the game object.
    protected boolean hidden; //Whether the object is hidden from the player or not.
    public String id; //Unique identifier for the game object.
    protected String name; //The name of the game object.

    //Default constructor for GameObject.
    public GameObject(){}

    //Constructor to initialize the GameObject with specific properties.
    public GameObject(String id, String name, String description, boolean hidden){
        this.id = id; //Set the unique ID for the object.
        this.name = name; //Set the name of the object.
        this.description = description; //Set the description of the object.
        this.hidden = hidden; //Set whether the object is hidden or not.
    }

    //Getter for the description of the object.
    public String getDescription(){
        return description;  //Returns the description of the object.
    }

    //Getter for the hidden status of the object.
    public boolean getHidden(){
        return hidden;  //Returns true if the object is hidden, otherwise false.
    }

    //Getter for the unique ID of the object.
    public String getId(){
        return id;  //Returns the ID of the object.
    }

    //Getter for the name of the object.
    public String getName(){
        return name;  //Returns the name of the object.
    }

    //Setter for the description of the object.
    public void setDescription(String description){
        this.description = description;  //Sets the description of the object.
    }

    //Setter for the hidden status of the object.
    public void setHidden(boolean hidden){
        this.hidden = hidden;  //Sets whether the object is hidden.
    }

    //Setter for the name of the object.
    public void setName(String name){
        this.name = name;  //Sets the name of the object.
    }

    /**
     * Returns a string representation of the game object, including its ID, name,
     * description, and visibility state.
     *
     * @return a string describing the game object
     */
    @Override
    public String toString() {
        return "GameObject {" +
               "id='" + id + '\'' +
               ", name='" + name + '\'' +
               ", description='" + description + '\'' +
               ", hidden=" + hidden +
               '}';
    }
}