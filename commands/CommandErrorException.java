package commands;

/**
 * Represents an exception thrown when an unrecognized or invalid command is encountered.
 * 
 * <p>
 * This exception is used to indicate parsing or processing errors related to commands entered by the player.
 * </p>
 */
public class CommandErrorException extends Exception {

    //Constructor to initialize the exception with a specific error message.
    public CommandErrorException(String error) {
        super(error); //Call the parent class (Exception) constructor to set the error message.
    }

    /**
     * Returns a string representation of the exception, including its message.
     *
     * @return a string describing the command error
     */
    @Override
    public String toString() {
        return "CommandError: " + getMessage(); //Return a formatted string that includes "CommandError:" followed by the exception message.
    }
}