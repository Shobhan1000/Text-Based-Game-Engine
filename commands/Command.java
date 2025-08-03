package commands;

import gameobjects.*;

/**
 * Represents an abstract command that can be executed within the game.
 * 
 * <p>
 * Subclasses should define specific types of commands and their behavior by 
 * implementing the {@link #execute(GameState)} method.
 * </p>
 */
public abstract class Command {

    //Field to store the type of command.
    public CommandType commandType;

    //Field to store an optional value associated with the command.
    public String value;

    //Constructor to initialize the command with a specific type and value.
    public Command(CommandType commandType, String value) {
        this.commandType = commandType; //Set the type of the command.
        this.value = value; //Set the optional value of the command.
    }

    //Default constructor.
    public Command() {}

    //Getter method to retrieve the type of the command.
    public CommandType getCommandType() {
        return commandType;
    }

    //Getter method to retrieve the value associated with the command.
    public String getValue() {
        return value;
    }

    //Abstract method that must be implemented by all subclasses.
    //This method will contain the specific logic for executing the command in the context of the game state.
    public abstract String execute(GameState gameState);
}