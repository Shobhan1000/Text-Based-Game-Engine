package gameobjects;

/**
 * Represents information about how an object can be used in the game.
 * 
 * <p>
 * This class stores details about the usage of an object, such as whether it has
 * already been used, the type of action it performs, the target of the action,
 * the result of the action, and any associated message.
 * </p>
 */
public class UseInformation {
    private boolean isUsed; //Indicates if the object has been used
    private String action; //Describes the action performed on the object
    private String target; //Describes the target of the action
    private String result; //Describes the result of the action
    private String message; //Provides additional message or context about the usage

    //Constructor to initialize a UseInformation object with the given parameters.
    public UseInformation(boolean isUsed, String action, String target, String result, String message){
        this.isUsed = isUsed;
        this.action = action;
        this.target = target;
        this.result = result;
        this.message = message;
    }

    //Gets the action performed by the object
    public String getAction(){
        return action;
    }

    //Gets the message associated with the usage of the object.
    public String getMessage(){
        return message;
    }

    //Gets the result of the action performed by the object.
    public String getResult(){
        return result;
    }

    //Gets the target of the action that can be performed by the object
    public String getTarget(){
        return target.split(" ")[0].toLowerCase();
    }

    //Checks if the object has been used.
    public boolean isUsed(){
        return isUsed;
    }

    //Sets the action performed by the object.
    public void setAction(String action){
        this.action = action;
    }

    //Sets the message providing details about the action.
    public void setMessage(String message){
        this.message = message;
    }

    //Sets the result of the action.
    public void setResult(String result){
        this.result = result;
    }

    //Sets the target of the action.
    public void setTarget(String target){
        this.target = target;
    }

    //Sets the usage status of the object.
    public void setUsed(boolean isUsed){
        this.isUsed = isUsed;
    }

    /**
     * Returns a string representation of the usage information, including all attributes.
     *
     * @return a string describing the usage information
     */
    @Override
    public String toString() {
        return "UseInformation{" +
                "isUsed=" + isUsed +
                ", action='" + action + '\'' +
                ", target='" + target + '\'' +
                ", result='" + result + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}