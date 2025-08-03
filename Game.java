import java.util.ArrayList;
import java.util.Scanner;

import commands.*;
import gameobjects.*;
import parser.*;
import utils.*;

/**
 * Main class for the game application. Handles game setup, input parsing, and game execution.
 * 
 * <p>
 * This class initializes the game state, reads user input, processes commands, and maintains the game loop.
 * </p>
 */
public class Game {
    private static GameState gameState; //Holds the current game state
    private static Scanner scanner; //Scanner object to get user input
    private static Parser parser; //Parser object to parse tokens into commands
    private static Tokeniser tokeniser; //Tokeniser object to tokenize user input
    private static Quit quit; //Quit command object to handle quitting the game

    //Default constructor for the Game class
    public Game() {}

    //Main method to start the game
    public static void main(String[] args) {
        setup(); //Set up the game state and initial configurations
        start(); //Start the game loop
    }

    //Sets up the initial game state, loads the game data from a file and prints the welcome messages.
    public static void setup() {

        scanner = new Scanner(System.in); //Initialize the scanner for user input
        parser = new Parser(); //Initialize the parser
        tokeniser = new Tokeniser(); //Initialize the tokeniser
        quit = new Quit(); //Initialize the quit command object

        String file = "game.txt"; //Specify the game data file
        gameState = GameStateFileParser.parse(file); //Parse the game state from the file

        //Display welcome messages and initial room details
        System.out.println("Welcome aboard Starline Cruises! Get ready for an unforgettable journey filled with relaxation, adventure, and exceptional service.");
        System.out.println("If you are unsure how to start type 'help' to see all the available commands, otherwise start the game by executing a command");
        System.out.println("You are currently in the " + gameState.getMap().getCurrentRoom().getName());
    }

    //Starts the main game loop, accepting and processing commands from the user.
    public static void start() {
        while (true) { //Infinite loop until the game ends
            System.out.println("Enter command: "); //Prompt user for input
            String userinput = scanner.nextLine(); //Read the user's input
    
            tokeniser.tokenise(userinput); //Tokenize the input
            ArrayList<Token> tokens = tokeniser.getTokens(); //Get the list of tokens
    
            try {
                //Parse the tokens into a Command object
                Command command = parser.parse(tokens);
    
                //Execute the command for the player's turn
                turn(command);
    
                //Check if the game should quit or if the player is defeated
                if (command instanceof Quit) {
                    break; //Exit the loop if Quit command is executed
                } else if (gameState.getPlayer().getHealth() == 0) {
                    System.out.println("You have been defeated by the zombie!");
                    System.out.println(quit.execute(gameState)); //Execute and print the quit command
                    break; //Exit the loop if the player has no health
                }
    
            } catch (CommandErrorException e) {
                //Handle invalid or erroneous commands
                System.out.println("Error: " + e.getMessage());
            }
        }
        scanner.close(); //Close the scanner after the game loop ends
    }    

    //Executes the specified command and handles different types of commands.
    public static void turn(Command command) {
        if (command instanceof Move) { //If the command is a Move command
            Move moveCommand = (Move) command;
            String result = moveCommand.execute(gameState); //Execute the move command

            //Handle different outcomes of the move command
            if (result.equals(" ")) {
                System.out.println("\nA door leading to a plank to jump off the ship. To be continued...\n");
                System.out.println(quit.execute(gameState)); //End the game with a quit message
                System.exit(0); //Exit the program
            } else {
                //Handle invalid directions or successful moves
                if (result.equals("There are no exits out of this room in that direction\n") || 
                    result.equals("Invalid direction\n") || 
                    result.equals("No exit found in that direction.")) {
                    System.out.println("\n" + result);
                } else if (result.equals(".")) {
                    //Success case for movement
                    System.out.println("\nYou have moved to: " + gameState.getMap().getCurrentRoom().getName() + "\n" + gameState.getMap().getCurrentRoom().getZombie().getName() + "\n");
                } else {
                    //Handle the generic success case for movement
                    System.out.println("\n" + result + "You have moved to: " + gameState.getMap().getCurrentRoom().getName() + "\n");
                } 
            }
        } else if (command instanceof Fight) { //If the command is a Fight command
            Fight fightCommand = (Fight) command;
            String result = fightCommand.execute(gameState); //Execute the fight command

            //Print the result of the fight
            if (!result.equals(" ")) {
                System.out.println(result);
            } else {
                System.out.println("Well done, the last riddle has been solved, you have successfully fought the zombie");
            }
        } else if (command instanceof Quit) { //If the command is a Quit command
            Quit quitCommand = (Quit) command;
            System.out.println(quitCommand.execute(gameState)); //Execute the quit command
        } else {
            //For all other commands, simply execute and print the result
            System.out.println(command.execute(gameState));
        }
    }
}