package commands;

import gameobjects.*;

/**
 * Represents the quit command, allowing the player to exit the game.
 * 
 * <p>
 * The quit command signals the end of the game session and provides a summary of the player's
 * current status before termination.
 * </p>
 */
public class Quit extends Command {

    //Constructor to initializes the Quit command with the command type QUIT and no associated value.
    public Quit() {
        super(CommandType.QUIT, null);
    }

    //Executes the Quit command.
    @Override
    public String execute(GameState gameState) {
        //Start building the quit message with the player's name.
        String quitmessage = "Game over: \nPlayer Name: " + gameState.getPlayer().getName() + "\n";

        //Add the player's inventory to the message.
        quitmessage = quitmessage + "Items: ";
        if (gameState.getPlayer().getInventory().isEmpty()) {
            //If the inventory is empty, indicate that in the message.
            quitmessage = quitmessage + "Item inventory is empty \n";
        } else {
            //Otherwise, list all items in the player's inventory.
            for (Item item : gameState.getPlayer().getInventory()) {
                quitmessage = quitmessage + item.getName().toLowerCase() + ",";
            }
        }

        //Add the player's equipment to the message.
        quitmessage = quitmessage + "\nEquipment: ";
        if (gameState.getPlayer().getEquipment().isEmpty()) {
            //If no equipment is found, indicate that in the message.
            quitmessage = quitmessage + "Equipment inventory is empty";
        } else {
            //Otherwise, list all equipment in the player's inventory.
            for (Equipment eq : gameState.getPlayer().getEquipment()) {
                quitmessage = quitmessage + eq.getName().toLowerCase() + ", ";
            }
        }

        //Add the player's score to the message and return the final message.
        return quitmessage += "\nScore: " + String.valueOf(gameState.getPlayer().getScore());
    }
}