package commands;

import gameobjects.*;

/**
 * Represents the use command, allowing the player to use equipment on a specific target in the game.
 * 
 * <p>
 * The use command checks if the player has the specified equipment and whether it can interact with
 * the target. The target can be a feature, item, or the current room, depending on the game context.
 * </p>
 */
public class Use extends Command {
    //The name of the equipment the player wants to use.
    protected String equipmentName;

    //The target the equipment is being used on.
    protected String target;

    //Constructor to initializes the Use command with equipment name and target.
    public Use(String equipmentName, String target) {
        super(CommandType.USE, target);  //Calls the parent constructor with the USE command type and the target.
        this.equipmentName = equipmentName;  //Sets the equipment name.
        this.target = target;  //Sets the target.
    }

    //Executes the Use command.
    @Override
    public String execute(GameState gameState) {
        //Check if the room has any features.
        if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).getFeatures().size() != 0) {
            Feature feature = gameState.getPlayer().getcurrentRoom(gameState.getMap()).getFeatures().get(0);  //Get the first feature in the room.

            //Check if the player has the specified equipment.
            if (gameState.getPlayer().hasEquipment(equipmentName)) {
                
                //If the equipment has already been used, return a message indicating it.
                if (gameState.getPlayer().getEquipment(equipmentName).getUseInformation().isUsed()) {
                    return "\nYou have already used " + equipmentName + "\n";
                } else {
                    //If the equipment has not been used and the target matches the feature name, use the equipment.
                    if (feature.getName().split(" ")[0].toLowerCase().equals(target.split(" ")[0].toLowerCase())) {
                        return gameState.getPlayer().getEquipment(equipmentName).use(feature, gameState);  //Perform the use action.
                    } else {
                        return "\nInvalid use target\n";  //If the feature name does not match the target, return an error message.
                    }
                }
            } else {
                return "\nYou do not have " + equipmentName + "\n";  //If the player does not have the equipment, return an error message.
            }
        } else {
            return "\nInvalid use target\n";  //If there are no features in the room, return an invalid target message.
        }
    }

    @Override
    public String toString() {
        return "Use command: " + equipmentName + " on " + target;  //Returns a string representation of the Use command.
    }
}