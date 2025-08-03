package commands;

import gameobjects.*;

//The Combine class is used to combine two items in the player's inventory.
public class Combine extends Command {
    //Fields to store the names of the two items to be combined.
    String item1;
    String item2;

    //Constructor to initialize the Combine command with the two items.
    public Combine(String item1, String item2) {
        //Call the parent class constructor with the command type.
        super(CommandType.COMBINE, null);
        //Set the item names from the parameters.
        this.item1 = item1;
        this.item2 = item2;
    }

    //The execute method performs the combination logic.
    @Override
    public String execute(GameState gameState) {
        //Retrieve the player object from the game state.
        Player player = gameState.getPlayer();

        //Check if the player has both items in their inventory.
        if (player.hasItem(item1.toLowerCase()) && player.hasItem(item2.toLowerCase())) {
            //Check if the combination is "m2" + "m3" or "m3" + "m2" for money combination.
            if ((player.getItem(item1).getId().equals("m2") && player.getItem(item2).getId().equals("m3")) || (player.getItem(item2).getId().equals("m2") && player.getItem(item1).getId().equals("m3"))) {
                
                //Add the new combined item to the player's inventory.
                player.addItem(new Item("m4", "Money(x2)", "Combination of 2 money", false));

                //Remove the original items used for the combination.
                player.removeItem(item1);
                player.removeItem(item2);

                //Call a method to add to the player's score after combining items.
                player.combineItems();

                //Return a success message to the player.
                return "Money has been combined and added to inventory (it can be uncombined using the 'uncombine' command)";
            
            //Check if the combination is "d1" + "s3" or "s3" + "d1".
            } else if ((player.getItem(item1).getId().equals("d1") && player.getItem(item2).getId().equals("s3")) || (player.getItem(item2).getId().equals("d1") && player.getItem(item1).getId().equals("s3"))) {
                
                //Add the new combined item to the player's inventory.
                player.addItem(new Item("s5", "Sword", "Combination of Stick and Diamond", false));

                //Remove the original items used for the combination.
                player.removeItem(item1);
                player.removeItem(item2);

                //Call a method to add to the player's score after combining items.
                player.combineItems();

                //Return a success message to the player.
                return "The stick and diamond have been combined to make a Sword, which has been added to inventory";
            
            } else {
                //If the items do not form a valid combination, return a failure message.
                return "These items cannot be combined";
            }
        } else {
            //If the player does not have the required items, return an error message.
            return "You do not have the required items for this combination";
        }
    }
}