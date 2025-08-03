package utils;

import java.io.*;
import java.util.HashMap;
import java.util.Scanner;

import gameobjects.*;

/**
 * Utility class for parsing a game state from a file.
 * 
 * <p>
 * This class reads a structured text file to create a {@code GameState} object,
 * including the player, map, rooms, items, equipment, features, and exits.
 * </p>
 */
public class GameStateFileParser {
    //Constructor for the GameStateFileParser class
    public GameStateFileParser() {}

    //Parses the game state from the game.txt file and returns a GameState object.
    public static GameState parse(String filename) {
        Map map = new Map(); //Create a new Map object to hold the rooms
        HashMap<String, Room> rooms = new HashMap<>(); //HashMap to store rooms by their names
        Player player = null; //Player object will be initialized later

        try (Scanner scanner = new Scanner(new File(filename))) { //Use scanner to read file line by line
            Room currentRoom = null; //Temporary variable to hold the current room being processed
            boolean isFirstRoom = true; //Flag to identify the first room

            //Loop through each line in the file
            while (scanner.hasNextLine() == true) {
                String currentline = scanner.nextLine().trim(); //Get the current line and trim leading and trailing spaces

                if (currentline.isEmpty() == true) { //Skip empty lines
                    continue;
                }

                //Split the line into type and data based on the first colon
                String[] parts = currentline.split(":", 2);
                String type = parts[0]; //Extract the type of data

                //Switch-case to handle different data types
                switch (type) {
                    case "player":
                        //Create a new player and assign it from the line data
                        player = new Player(parts[1]); 
                        break;
                    case "map":
                        //Initialize a new map
                        map = new Map(); 
                        break;
                    case "room":
                        //Split room details and create a new Room object
                        String[] roomDetails = parts[1].split(",", 4);
                        currentRoom = new Room(roomDetails[0], roomDetails[1], roomDetails[2], Boolean.parseBoolean(roomDetails[3]));
                        rooms.put(roomDetails[0], currentRoom); //Add the room to the rooms HashMap
                        map.addRoom(currentRoom); //Add the room to the map

                        //Set the first room as the current room in the map
                        if (isFirstRoom) {
                            map.setCurrentRoom(roomDetails[0]);
                            isFirstRoom = false; //Set the flag to false after the first room is processed
                        }
                        break;
                    case "container":
                        //Process container data and add to the current room
                        String[] containerDetails = parts[1].split(",", 4);
                        Container container = new Container(containerDetails[0], containerDetails[1], containerDetails[2], Boolean.parseBoolean(containerDetails[3]));
                        currentRoom.addFeature(container);
                        break;
                    case "exit":
                        //Process exit data and add to the current room
                        String[] exitDetails = parts[1].split(",", 5);
                        Exit exit = new Exit(exitDetails[0], exitDetails[1], exitDetails[2], exitDetails[3], Boolean.parseBoolean(exitDetails[4]));
                        currentRoom.addExit(exit); 
                        break;
                    case "equipment":
                        //Process equipment data and add to the current room
                        String[] equipmentDetails = parts[1].split(",", 8);
                        UseInformation useInfo = new UseInformation(false, equipmentDetails[4], equipmentDetails[5], equipmentDetails[6], equipmentDetails[7]);
                        Equipment equipment = new Equipment(equipmentDetails[0], equipmentDetails[1], equipmentDetails[2], Boolean.parseBoolean(equipmentDetails[3]), useInfo);
                        currentRoom.addEquipment(equipment);
                        break;
                    case "item":
                        //Process item data and add to the current room
                        String[] itemDetails = parts[1].split(",", 4);
                        Item item = new Item(itemDetails[0], itemDetails[1], itemDetails[2], Boolean.parseBoolean(itemDetails[3]));
                        currentRoom.addItem(item); 
                        break;
                    case "feature":
                        //Process feature data and add to the current room
                        String[] featureDetails = parts[1].split(",", 4);
                        Feature feature = new Feature(featureDetails[0], featureDetails[1], featureDetails[2], Boolean.parseBoolean(featureDetails[3]));
                        currentRoom.addFeature(feature); 
                        break;
                    case "zombie":
                        //Process zombie data and add to the current room
                        String[] zombieDetails = parts[1].split(",", 10);
                        Zombie zombie = new Zombie(zombieDetails[0], zombieDetails[1], zombieDetails[2], Boolean.parseBoolean(zombieDetails[3]), zombieDetails[4], zombieDetails[5], Boolean.parseBoolean(zombieDetails[6]), zombieDetails[7], zombieDetails[8], Boolean.parseBoolean(zombieDetails[9]));
                        currentRoom.addZombie(zombie); 
                        break;
                    default:
                        //Handle unrecognized types
                        System.err.println("Unknown type: " + type);
                        break;
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace(); //Print the error if the file is not found
        }

        //Return the final GameState object with the map and player
        return new GameState(map, player);
    }
}