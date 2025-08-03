package commands;

import gameobjects.*;

/**
 * Represents the look command, allowing the player to examine various elements of the game world.
 * 
 * <p>
 * The look command can provide details about the current room, its exits, features, or specific items and equipment.
 * Hidden objects are not included in the output unless explicitly revealed.
 * </p>
 */
public class Look extends Command {
    //The target to look at.
    String target;

    //Constructor to initialize the Look command with the target to inspect.
    public Look(String target) {
        //Call the parent Command constructor with the LOOK command type and the provided target.
        super(CommandType.LOOK, target);
        this.target = target;
    }

    //Executes the Look command.
    @Override
    public String execute(GameState gameState) {
        //Determine what the player is trying to look at based on the target.
        switch (target) {
            case "room":
                //Return details about the current room.
                return gameState.getPlayer().getcurrentRoom(gameState.getMap()).displayRoomDetails(gameState.getPlayer().getcurrentRoom(gameState.getMap()));
            case "exits":
                //Return details about the available exits in the current room.
                return "\nThe available exits are:" + gameState.getPlayer().getcurrentRoom(gameState.getMap()).displayExitDetails(gameState.getPlayer().getcurrentRoom(gameState.getMap()));
            case "features":
                //Return details about the features present in the current room.
                return "\n" + "You also see: " + gameState.getPlayer().getcurrentRoom(gameState.getMap()).getFeatures().get(0).getName().toLowerCase() + " - " + gameState.getPlayer().getcurrentRoom(gameState.getMap()).getFeatures().get(0).getDescription() + "\n";
            default:
                //If the target is not "room", "exits", or "features", call featureorItemorEquipment to handle other cases.
                return featureorItemorEquipment(gameState);
        }
    }

    //Handles looking at specific features, items, or equipment within the game.
    public String featureorItemorEquipment(GameState gameState) {
        //Check if the target matches a feature in the current room.
        if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).getFeatureByName(target) != null) {
            if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).getFeatureByName(target) instanceof Container) {
                //If the feature is a container, return details about it.
                return gameState.getPlayer().getcurrentRoom(gameState.getMap()).lookContainer(gameState.getPlayer().getcurrentRoom(gameState.getMap()), gameState.getPlayer());
            } else {
                //Otherwise, return details about the feature.
                return gameState.getPlayer().getcurrentRoom(gameState.getMap()).lookFeature(gameState.getPlayer().getcurrentRoom(gameState.getMap()), gameState.getPlayer());
            }
        }

        //Check if the player has the target item in their inventory.
        else if (gameState.getPlayer().hasItem(target)) {
            return "\n" + gameState.getPlayer().getItem(target).getDescription() + "\n";
        } else if (gameState.getPlayer().hasItemByID(target)) {
            return "\n" + gameState.getPlayer().getItemByID(target).getDescription() + "\n";
        }

        //Check if the current room contains the target item and it's visible.
        else if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).hasItem(target)) {
            if (!gameState.getPlayer().getcurrentRoom(gameState.getMap()).getItemByName(target).getHidden()) {
                return "\n" + gameState.getPlayer().getcurrentRoom(gameState.getMap()).getItemByName(target).getDescription() + "\n";
            } else {
                return "";
            }
        } else if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).hasItemByID(target)) {
            if (!gameState.getPlayer().getcurrentRoom(gameState.getMap()).getItem(target).getHidden()) {
                return "\n" + gameState.getPlayer().getcurrentRoom(gameState.getMap()).getItem(target).getDescription() + "\n";
            } else {
                return "";
            }
        }

        //Check if the player has the target equipment in their inventory.
        else if (gameState.getPlayer().hasEquipment(target)) {
            return "\n" + gameState.getPlayer().getEquipment(target).getDescription() + "\n";
        } else if (gameState.getPlayer().hasEquipmentByID(target)) {
            return "\n" + gameState.getPlayer().getEquipmentByID(target).getDescription() + "\n";
        }

        //Check if the current room contains the target equipment and it's visible.
        else if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).hasEquipment(target)) {
            if (!gameState.getPlayer().getcurrentRoom(gameState.getMap()).getEquipmentByName(target).getHidden()) {
                return "\n" + gameState.getPlayer().getcurrentRoom(gameState.getMap()).getEquipmentByName(target).getDescription() + "\n";
            } else {
                return "";
            }
        } else if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).hasEquipmentByID(target)) {
            if (!gameState.getPlayer().getcurrentRoom(gameState.getMap()).getEquipment(target).getHidden()) {
                return "\n" + gameState.getPlayer().getcurrentRoom(gameState.getMap()).getEquipment(target).getDescription() + "\n";
            } else {
                return "";
            }
        }

        //If the target is not recognized, return an error message.
        else {
            return "\nUnrecognised target\n";
        }
    }

    /**
     * Returns a string representation of the Look command.
     *
     * @return A string indicating the target being looked at.
     */
    @Override
    public String toString() {
        return "LOOK: " + getValue();
    }
}