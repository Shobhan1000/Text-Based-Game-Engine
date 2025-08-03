package gameobjects;

//The Equipment class represents an item that can be used in the game, and it extends GameObject and implements the Usable interface.
public class Equipment extends GameObject implements Usable {
    //The useInformation stores the details about how the equipment can be used.
    protected UseInformation useInformation;

    //Constructor to initialize an Equipment object.
    public Equipment(String id, String name, String description, boolean hidden, UseInformation useInformation) {
        super(id, name, description, hidden);  //Calls the parent class constructor.
        this.useInformation = useInformation;  //Sets the use information for the equipment.
    }

    //Getter for useInformation.
    public UseInformation getUseInformation() {
        return useInformation;  //Returns the use information of the equipment.
    }

    //Setter for useInformation.
    public void setUseInformation(UseInformation useInformation) {
        this.useInformation = useInformation;  //Sets the use information to the given value.
    }

    //Attempts to use the equipment on a target in the game.
    public String use(GameObject target, GameState gameState) {      
        //Check if the room contains items.
        if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).getItems().size() != 0) {
            //Check if the room has the item that is given to the user for using the piece of equipment.
            if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).getItemByName(useInformation.getResult()) == null) {
                if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).getItem(useInformation.getResult()) != null){
                    gameState.getPlayer().getcurrentRoom(gameState.getMap()).getItem(useInformation.getResult()).setHidden(false);  //Reveals the item.
                    gameState.getPlayer().addItem(gameState.getPlayer().getcurrentRoom(gameState.getMap()).getItem(useInformation.getResult()));  //Adds the item to the inventory.
                    getUseInformation().setUsed(true);  //Marks equipment as used.
                    gameState.getPlayer().removeEquipment(name.split(" ")[0].toLowerCase());  //Removes the equipment.
                    gameState.getPlayer().solvePuzzle();  //Updates the player's score for solving a puzzle
                    return useInformation.getMessage();  //Returns the message describing the use action.
                }else{
                    return "This is the wrong key"; //If it doesn't then tell the user they are using the wrong key
                }
            }else{
                gameState.getPlayer().getcurrentRoom(gameState.getMap()).getItemByName(useInformation.getResult()).setHidden(false);  //Reveals the item.
                gameState.getPlayer().addItem(gameState.getPlayer().getcurrentRoom(gameState.getMap()).getItemByName(useInformation.getResult()));  //Adds the item to the inventory.
                gameState.getPlayer().getEquipment(name.split(" ")[0].toLowerCase()).getUseInformation().setUsed(true);  //Marks equipment as used.
                gameState.getPlayer().removeEquipment(name.split(" ")[0].toLowerCase());  //Removes the equipment.
                gameState.getPlayer().solvePuzzle();  //Updates the player's score for solving a puzzle
                return useInformation.getMessage();  //Returns the message describing the use action.
            }
        }else{
            //If no items are in the room, simply use the equipment on its target.
            gameState.getPlayer().getEquipment(name.split(" ")[0].toLowerCase()).getUseInformation().setUsed(true);  //Marks the equipment as used.
            gameState.getPlayer().removeEquipment(name.split(" ")[0].toLowerCase());  //Removes the equipment from the inventory.
            return useInformation.getMessage();  //Returns the message associated with using the equipment.
        }
    }

    /**
     * Returns a string representation of the Equipment object.
     * This includes the information inherited from the GameObject class (such as id, name, and description),
     * along with the specific use information for the equipment.
     *
     * @return a string describing the equipment.
     */
    @Override
    public String toString() {
        return super.toString() + ", useInformation=" + useInformation;  //Combines the string from the GameObject class and use information.
    }
}