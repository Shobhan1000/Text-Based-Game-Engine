package commands;

import gameobjects.*;

/**
 * Represents the status command, allowing the player to retrieve information
 * about their inventory, specific items, or their overall status.
 * 
 * <p>
 * The status command can display a list of items in the player's inventory, 
 * provide details about a specific item, or show the player's general status.
 * </p>
 */
public class Status extends Command {
    //The topic to display the status for.
    protected String statustopic;

    //Constructor to initializes the Status command with a specific topic.
    public Status(String topic) {
        super(CommandType.STATUS, topic);  //Calls the parent constructor with the status type and topic.
        this.statustopic = topic;  //Sets the statustopic value.
    }

    //Executes the Status command.
    @Override
    public String execute(GameState gameState) {
        //Checks if the player has the item specified by statustopic.
        if (gameState.getPlayer().hasItem(statustopic)) {
            return "\n" + gameState.getPlayer().getItem(statustopic).getDescription() + "\n";  //Return item description.
        } 
        //Checks if the player has the equipment specified by statustopic.
        else if (gameState.getPlayer().hasEquipment(statustopic)) {
            return "\n" + gameState.getPlayer().getEquipment(statustopic).getDescription() + "\n";  //Return equipment description.
        } 
        //Checks if the player's current room is not null.
        else if (gameState.getPlayer().getcurrentRoom(gameState.getMap()) != null) {
            //Checks if the current room contains an item with the specified statustopic.
            if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).hasItem(statustopic)) {
                //If the item is not hidden, return the item's description.
                if (!gameState.getPlayer().getcurrentRoom(gameState.getMap()).getItemByName(statustopic).getHidden()) {
                    return "\n" + gameState.getPlayer().getcurrentRoom(gameState.getMap()).getItemByName(statustopic).getDescription() + "\n";
                } else {
                    return "\nYou have not yet discovered the item in this room\n";  //Item is hidden.
                }
            } 
            //Checks if the current room contains equipment with the specified statustopic.
            else if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).hasEquipment(statustopic)) {
                //If the equipment is not hidden, return the equipment's description.
                if (!gameState.getPlayer().getcurrentRoom(gameState.getMap()).getEquipmentByName(statustopic).getHidden()) {
                    return "\n" + gameState.getPlayer().getcurrentRoom(gameState.getMap()).getEquipmentByName(statustopic).getDescription() + "\n";
                } else {
                    return "\nYou have not yet discovered the piece of equipment in this room\n";  //Equipment is hidden.
                }
            }
            //Checks if the current room has a feature with the specified statustopic.
            else if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).getFeatureByName(statustopic) != null) {
                return "\n" + gameState.getPlayer().getcurrentRoom(gameState.getMap()).getFeatureByName(statustopic).getDescription() + "\n";
            } 
            //Default case for handling various status topics.
            else {
                return handleDefaultStatus(gameState);
            }
        } 
        //Case when the statustopic is not an item or an equipment that they have or that is in a room.
        else {
            return handleDefaultStatus(gameState);  //Handles default status for inventory, player, map, and score.
        }
    }

    //Handles the default status topics like inventory, player, map, and score.
    private String handleDefaultStatus(GameState gameState) {
        switch (statustopic) {
            case "inventory":
                //Displays both the player's item and equipment inventories.
                return gameState.getPlayer().displayItemInventory() + "\n" + gameState.getPlayer().displayEquipmentInventory();
            case "player":
                //Displays the player's status (e.g., health, score).
                return gameState.getPlayer().toString();
            case "map":
                //Displays the map of the current game world.
                return gameState.getMap().displayMap();
            case "score":
                //Displays the player's score.
                return String.valueOf(gameState.getPlayer().getScore());
            default:
                return "";  //If the statustopic is unrecognized, return an empty string.
        }
    }

    @Override
    public String toString() {
        return "STATUS: " + getValue();  //Returns a string representation of the status command.
    }
}