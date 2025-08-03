package gameobjects;

/**
 * Represents an interface for objects that can be used within the game.
 * 
 * <p>
 * Objects implementing this interface must define methods to manage their use
 * information and provide their name.
 * </p>
 */
public interface Usable {
    //Returns the name of the object that implements this interface.
    public String getName();

    //Retrieves the usage information for the object.
    public UseInformation getUseInformation();

    //Sets the usage information for the object.
    public void setUseInformation(UseInformation useInfo);
}