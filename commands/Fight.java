package commands;

import gameobjects.*;

//The Fight class represents a command for the player to engage in a fight with the zombie by solving riddles.
public class Fight extends Command {
    //Field to store the player's answer to the riddle.
    private String answer;

    //Constructor to initialize the Fight command with the player's answer.
    public Fight(String answer) {
        //Call the parent Command constructor with the FIGHT command type and the answer.
        super(CommandType.FIGHT, answer);
        //Set the answer field.
        this.answer = answer;
    }

    //Executes the fight command.
    @Override
    public String execute(GameState gameState) {
        //Check if the current room has any zombies.
        if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).getZombies().isEmpty()) {
            return "This room doesn't have a zombie";
        } else {
            //If the player's answer is "zombie", provide the first riddle.
            if (answer.equals("zombie")) {
                return "The first riddle is:\n" + gameState.getPlayer().getcurrentRoom(gameState.getMap()).getZombie().getRiddle1() + 
                       " You must answer riddles by using the command 'fight' followed by a space and your answer";
            }
            //Check if the player's answer matches the answer to the first riddle.
            else if (answer.toLowerCase().equals(gameState.getPlayer().getcurrentRoom(gameState.getMap()).getZombie().getAnswer1())) {
                if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).getZombie().getSolved1() == false) {
                    //Mark the first riddle as solved.
                    gameState.getPlayer().getcurrentRoom(gameState.getMap()).getZombie().setSolved1(true);
                    //Update the player's score after solving the riddle.
                    gameState.getPlayer().solveRiddle();
                    return "Well done, the first riddle has been solved\nThe next riddle is:\n" + gameState.getPlayer().getcurrentRoom(gameState.getMap()).getZombie().getRiddle2();
                } else {
                    return "You have already solved this riddle";
                }
            }
            //Check if the player's answer matches the answer to the second riddle.
            else if (answer.toLowerCase().equals(gameState.getPlayer().getcurrentRoom(gameState.getMap()).getZombie().getAnswer2())) {
                if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).getZombie().getSolved2() == false) {
                    //Mark the second riddle as solved.
                    gameState.getPlayer().getcurrentRoom(gameState.getMap()).getZombie().setSolved2(true);
                    //Update the player's score after solving the riddle.
                    gameState.getPlayer().solveRiddle();
                    return "Well done, the second riddle has been solved\nThe last riddle is:\n" + gameState.getPlayer().getcurrentRoom(gameState.getMap()).getZombie().getRiddle3();
                } else {
                    return "You have already solved this riddle";
                }
            }
            //Check if the player's answer matches the answer to the third riddle.
            else if (answer.toLowerCase().equals(gameState.getPlayer().getcurrentRoom(gameState.getMap()).getZombie().getAnswer3())) {
                if (gameState.getPlayer().getcurrentRoom(gameState.getMap()).getZombie().getSolved3() == false) {
                    //Mark the third riddle as solved.
                    gameState.getPlayer().getcurrentRoom(gameState.getMap()).getZombie().setSolved3(true);
                    //Update the player's score after solving the riddle.
                    gameState.getPlayer().solveRiddle();
                    return "Well done, you have solved all the riddles!";
                } else {
                    return "You have already solved this riddle";
                }
            }
            //If the answer does not match any riddle, reduce the player's health.
            else {
                gameState.getPlayer().failRiddle();
                return "Invalid answer (Health -10)";
            }
        }
    }
}