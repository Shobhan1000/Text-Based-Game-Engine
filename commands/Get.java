package commands;

import gameobjects.*;

/**
 * Represents the get command, allowing the player to pick up an item from the current room and add it to their inventory.
 * 
 * <p>
 * This command checks if the specified item is present in the current room. If the item exists and the player
 * does not already have it, the item is added to the player's inventory and removed from the room. Otherwise,
 * an appropriate message is returned.
 * </p>
 */
public class Get extends Command {

    //Constructor to initialize the Get command with the name of the item to be picked up.
    public Get(String item) {
        //Call the parent Command constructor with the GET command type and the item name.
        super(CommandType.GET, item);
    }

    //Executes the Get command.
    @Override
    public String execute(GameState gameState) {
        //Check if the room contains items.
        if (!gameState.getPlayer().getcurrentRoom(gameState.getMap()).getItems().isEmpty()) {
            //Check if the room has the specified item.
            if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).hasItem(this.getValue())) {
                //Check if the player does not already have the item, or if the item is "money" (as it can be collected multiple times).
                if (!gameState.getPlayer().hasItem(this.getValue()) || this.getValue().equals("money")) {
                    //Check if the item is not hidden.
                    if (!gameState.getPlayer().getcurrentRoom(gameState.getMap()).getItemByName(this.getValue()).getHidden()) {
                        //Add the item to the player's inventory and remove it from the room.
                        gameState.getPlayer().addItem(gameState.getPlayer().getcurrentRoom(gameState.getMap()).getItemByName(this.getValue()));
                        gameState.getPlayer().getcurrentRoom(gameState.getMap()).removeItem(this.getValue());
                        return "You pick up: " + gameState.getPlayer().getItem(this.getValue()).getName();
                    } else {
                        //Output if item is hidden and cannot be picked up.
                        return "You have not yet discovered the item in this room";
                    }
                } else {
                    //Output if player already has the item.
                    return "You already have " + gameState.getPlayer().getItem(this.getValue()).getName();
                }
            } else {
                //Output if the item is not found in the room.
                return "No " + this.getValue() + " to get.";
            }
        } 
        //Check if the room contains equipment.
        else if (!gameState.getPlayer().getcurrentRoom(gameState.getMap()).getEquipments().isEmpty()) {
            //Check if the room has the specified equipment.
            if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).hasEquipment(this.getValue())) {
                //Check if the player does not already have the equipment.
                if (!gameState.getPlayer().hasEquipment(this.getValue())) {
                    //Check if the equipment is not hidden.
                    if (!gameState.getPlayer().getcurrentRoom(gameState.getMap()).getEquipmentByName(this.getValue()).getHidden()) {
                        //Add the equipment to the player's equipment inventory and remove it from the room.
                        gameState.getPlayer().addEquipment(gameState.getPlayer().getcurrentRoom(gameState.getMap()).getEquipmentByName(this.getValue()));
                        gameState.getPlayer().getcurrentRoom(gameState.getMap()).removeEquipment(this.getValue());
                        return "You pick up: " + gameState.getPlayer().getEquipment(this.getValue()).getName();
                    } else {
                        //Output if equipment is hidden and cannot be picked up.
                        return "You have not yet discovered the piece of equipment in this room";
                    }
                } else {
                    //Output if player already has the equipment.
                    return "You already have " + gameState.getPlayer().getEquipment(this.getValue()).getName();
                }
            } else {
                //Output if the equipment is not found in the room.
                return "No " + this.getValue() + " to get.";
            }
        } 
        //Check if the player already has the specified equipment.
        else if (gameState.getPlayer().hasEquipment(this.getValue())) {
            return "You already have " + gameState.getPlayer().getEquipment(this.getValue()).getName();
        } 
        //Check if the player already has the specified item.
        else if (gameState.getPlayer().hasItem(this.getValue())) {
            return "You already have " + gameState.getPlayer().getItem(this.getValue()).getName();
        } 
        //If the item or equipment is not found anywhere, return an error message.
        else {
            return "No " + this.getValue() + " to get.";
        }
    }

    /**
     * Returns a string representation of the Get command.
     *
     * @return A string indicating the item has been added to the inventory.
     */
    @Override
    public String toString() {
        return "GET: " + this.getValue() + " has been added to inventory";
    }
}