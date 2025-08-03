package commands;

import gameobjects.*;

/**
 * Represents the move command, allowing the player to navigate to a different room in the game world.
 * 
 * <p>
 * The move command checks if the specified direction corresponds to an available exit in the current room.
 * If a matching exit is found, the player's location is updated to the connected room.
 * </p>
 */
public class Move extends Command {
    //The direction in which the player wants to move.
    String movedirection;

    //Constructor to initialize the Move command with the specified direction.
    public Move(String direction) {
        //Call the parent Command constructor with the MOVE command type and the provided direction.
        super(CommandType.MOVE, direction);
        this.movedirection = direction;
    }

    //Executes the Move command.
    @Override
    public String execute(GameState gameState) {
        //Check if the current room has any exits.
        if (!gameState.getPlayer().getcurrentRoom(gameState.getMap()).getExits().isEmpty()) {
            //Retrieve the first exit in the room's exit list.
            Exit roomexit = gameState.getPlayer().getcurrentRoom(gameState.getMap()).getExits().get(0);

            //Check if the exit is not hidden.
            if (!roomexit.getHidden()) {
                //Check if the exit's name matches the player's intended move direction.
                if (roomexit.getName().equals(movedirection)) {
                    //If the current room's ID is "g1", return an empty response as it is the last room.
                    if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).getId().equals("g1")) {
                        return " ";
                    }

                    //Update the player's position on the map based on the move direction.
                    switch (movedirection) {
                        case "north":
                            gameState.getMap().changePlayerPos(-1, 0);
                            break;
                        case "east":
                            gameState.getMap().changePlayerPos(0, 1);
                            break;
                        case "south":
                            gameState.getMap().changePlayerPos(1, 0);
                            break;
                        case "west":
                            gameState.getMap().changePlayerPos(0, -1);
                            break;
                    }

                    //Mark the current room as not hidden.
                    gameState.getPlayer().getcurrentRoom(gameState.getMap()).setHidden(false);

                    //Update the current room in the map to the next room connected by the exit.
                    gameState.getMap().setCurrentRoom(roomexit.getNextRoom());

                    //Update the player's score to indicate that they have visited a new room.
                    gameState.getPlayer().visitRoom();

                    //Check if the new room has any zombies.
                    if (gameState.getMap().getCurrentRoom().getZombies().isEmpty()) {
                        //If no zombies are present, return a success message indicating the move direction.
                        return "Moving towards " + movedirection + "\n";
                    } else {
                        //If zombies are present, return a placeholder string.
                        return ".";
                    }
                } else {
                    //If the direction is valid but no exit exists in that direction, return a message.
                    if (movedirection.equals("north") || movedirection.equals("east") || movedirection.equals("south") || movedirection.equals("west")) {
                        return "There are no exits out of this room in that direction\n";
                    } else {
                        //If the direction is invalid, return an error message.
                        return "Invalid direction\n";
                    }
                }
            } else {
                //If the exit is hidden, return a message indicating no exit was found.
                return "No exit found in that direction.";
            }
        } else {
            //If the room has no exits at all, return a message indicating no exit was found.
            return "No exit found in that direction.";
        }
    }

    /**
     * Returns a string representation of the Move command.
     *
     * @return A string indicating the move direction.
     */
    @Override
    public String toString() {
        return "MOVE: " + getValue();
    }
}