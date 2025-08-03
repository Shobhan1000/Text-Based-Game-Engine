package commands;

import gameobjects.*;

//The Uncombine class represents a command that "uncombines" a combined item in the player's inventory.
public class Uncombine extends Command {

    //Constructor to initializes the Uncombine command with no specific value.
    public Uncombine(){
        super(CommandType.UNCOMBINE, null);  //Calls the parent constructor with the UNCOMBINE command type and no specific value.
    }

    //Executes the Uncombine command.
    @Override
    public String execute(GameState gameState) {
        //Check if the player has an item "Money(x2)" in their inventory.
        if (gameState.getPlayer().hasItem("Money(x2)")) {
            //If the player has "Money(x2)", we create two new "Money" items with different descriptions.
            gameState.getPlayer().addItem(new Item("m2", "Money(1)", "Money which can be used to invest into the business. (can be combined with other money)", false));
            gameState.getPlayer().addItem(new Item("m3", "Money(2)", "Money which has been found in the cash register. (can be combined with other money)", false));

            //Remove the "Money(x2)" item from the player's inventory since it has been uncombined.
            gameState.getPlayer().removeItem("Money(x2)");

            //Return a message indicating the uncombine was successful and the new items were added.
            return "Money(x2) has been uncombined and 2 different money have been added to your inventory";
        } else {
            //If the player doesn't have "Money(x2)", return a message indicating there is nothing to uncombine.
            return "You do not have any items in your inventory that can be uncombined";
        }
    }
}