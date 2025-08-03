package commands;

import gameobjects.*;

/**
 * Represents the drop command, allowing the player to drop an item from their inventory into the current room.
 * 
 * <p>
 * This command checks if the player possesses the specified item and, if so, removes it from their inventory
 * and adds it to the current room. If the player does not have the item, an error message is returned.
 * </p>
 */
public class Drop extends Command {

   //Constructor to initialize the Drop command with the name of the item to drop.
   public Drop(String item) {
      //Call the parent Command constructor with the DROP command type and the item name.
      super(CommandType.DROP, item);
   }

   //Executes the drop command.
   @Override
   public String execute(GameState gameState) {

      //Check if the player has the item in their inventory.
      if (gameState.getPlayer().hasItem(this.getValue()) == true) {
         //Add the item to the current room's items.
         gameState.getPlayer().getcurrentRoom(gameState.getMap()).addItem(gameState.getPlayer().getItem(this.getValue()));

         //Ensure the item is visible in the room.
         gameState.getPlayer().getcurrentRoom(gameState.getMap()).getItemByName(this.getValue()).setHidden(false);

         //Remove the item from the player's inventory.
         gameState.getPlayer().removeItem(this.getValue());

         //Return a success message indicating the item was dropped.
         return "You drop: " + gameState.getPlayer().getcurrentRoom(gameState.getMap()).getItemByName(this.getValue()).getName();

      //Check if the player has the equipment in their equipment inventory.
      } else if (gameState.getPlayer().hasEquipment(this.getValue()) == true) {
         //Add the equipment to the current room's equipment.
         gameState.getPlayer().getcurrentRoom(gameState.getMap()).addEquipment(gameState.getPlayer().getEquipment(this.getValue()));

         //Ensure the equipment is visible in the room.
         gameState.getPlayer().getcurrentRoom(gameState.getMap()).getEquipmentByName(this.getValue()).setHidden(false);

         //Remove the equipment from the player's possession.
         gameState.getPlayer().removeEquipment(this.getValue());

         //Return a success message indicating the equipment was dropped.
         return "You drop: " + gameState.getPlayer().getcurrentRoom(gameState.getMap()).getEquipmentByName(this.getValue()).getName();

      //If the player does not have the item or equipment, return an error message.
      } else {
         return "You cannot drop " + this.getValue();
      }
   }

   /**
    * Returns a string representation of the Drop command.
    *
    * @return A string indicating the item has been dropped.
    */
   @Override
   public String toString() {
      return "DROP: " + this.getValue() + " has been dropped";
   }
}