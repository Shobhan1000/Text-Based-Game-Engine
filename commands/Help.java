package commands;

import gameobjects.*;

/**
 * Represents the help command, providing the player with instructions or information
 * about various topics related to the game.
 * 
 * <p>
 * The help command displays information on how to play the game, including details about 
 * available commands, their syntax, and their purpose.
 * </p>
 */
public class Help extends Command {

    //Constructor to initialize the Help command with a specific topic.
    public Help(String topic) {
        //Call the parent Command constructor with the HELP command type and the provided topic.
        super(CommandType.HELP, topic);
    }

    //Executes the Help command.
    @Override
    public String execute(GameState gameState) {
        //Check if the help topic is null or "eol" (end of line), which indicates the user wants the general help menu.
        if (this.getValue() == "eol" || this.getValue() == null) {
            return "\nWelcome to the game!\nThese are the commands that can be used in the game: \n" +
                "- MOVE: Allows you to move to another location in a specific direction (e.g. 'move west') \n" +
                "- USE: Allows you to use an item or a piece of equipment from your inventory (e.g. 'use old key on slot machine') \n" +
                "- GET: Allows you to pick up an item from the room you are currently in (e.g. 'get old key') \n" +
                "- DROP: Allows you to drop an item into the room you are currently in (e.g. 'drop old key') \n" +
                "- LOOK: Allows you to look around in the room you are currently in or to look at a feature within the room (e.g. 'look room' or 'look item') \n" +
                "- STATUS: Allows you to view your current status (e.g. 'status map' - to view the map) \n" +
                "- HELP: Displays a help menu with all the possible commands or a specific topic if specified by you (e.g. 'help status') \n" +
                "- COMBINE: Allows you to combine two items (e.g. 'combine money with money') \n" +
                "- UNCOMBINE: Allows you to uncombine two items \n" +
                "- FIGHT: Allows you to fight the zombie \n" +
                "- QUIT: Ends the game\n";
        }

        //Use a switch statement to provide detailed help for specific topics.
        switch (this.getValue()) {
            case "move":
                return "\nMOVE Command: Use the 'move' command to move to another location in a specific direction (e.g. 'move west')\n";
            case "use":
                return "\nUSE Command: Use the 'use' command to use an item or a piece of equipment from your inventory (e.g. 'use old key on slot machine')\n";
            case "get":
                return "\nGET Command: Use the 'get' command to pick up an item from the room you are currently in (e.g. 'get old key')\n";
            case "drop":
                return "\nDROP Command: Use the 'drop' command to drop an item into the room you are currently in (e.g. 'drop old key')\n";
            case "look":
                return "\nLOOK Command: Use the 'look' command to look around in the room you are currently in or to look at a feature within the room (e.g. 'look room' or 'look item')\n";
            case "status":
                return "\nSTATUS Command: Use the 'status' command to view your current status (e.g. 'status map' - to view the map)\n";
            case "combine":
                return "\nCOMBINE Command: Use the 'combine' command to combine two items (e.g. 'combine money with money')\n";
            case "uncombine":
                return "\nUNCOMBINE Command: Use the 'uncombine' command to uncombine two items\n";
            case "fight":
                return "\nFIGHT Command: Use the 'fight' command to fight the zombie\n";
            case "quit":
                return "\nQUIT Command: Use the 'quit' command to end the game\n";
            default:
                //If no specific help is available for the topic, return a default message.
                return "\nNo help available for the topic: " + this.getValue() + "\n";
        }
    }

    /**
     * Returns a string representation of the Help command.
     *
     * @return A string indicating the help topic requested.
     */
    @Override
    public String toString() {
        return "HELP: " + this.getValue();
    }
}