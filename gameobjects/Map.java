package gameobjects;

import java.util.ArrayList;
import java.util.HashMap;

/**
import java.io.*;
import java.nio.file.*;
import utils.*;
*/

/**
 * Represents the game map, which consists of a collection of rooms and the current room the player is in.
 * 
 * <p>
 * The map allows for navigation between rooms, adding new rooms, and managing the current room context.
 * </p>
 */
public class Map {
    
    private Room room; //Current room the player is in
    private char[][] map; //2D character array to represent the map layout
    protected ArrayList<Room> rooms; //List to hold all the rooms in the map
    public HashMap<String, int[]> roomPos; //Mapping of room IDs to their grid coordinates
    private int posX; //Player's current x-coordinate on the map
    private int posY; //Player's current y-coordinate on the map

    //Constructor to initialize the map and rooms
    public Map() {
        this.rooms = new ArrayList<>(); //Initialize the rooms list
        this.map = new char[4][4]; //Initialize the 4x4 grid map
        this.roomPos = new HashMap<>(); //Initialize the room position map
        startMap(); //Set up the map by placing rooms
        this.posX = 0; //Initialize player's x position at 0
        this.posY = 0; //Initialize player's y position at 0
    }

    //Method to initialize the map by placing rooms at predefined positions
    public void startMap() {
        //Fill the map with '-' to represent empty spaces initially
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                map[i][j] = '-';
            }
        }

        //Place rooms at specific coordinates
        placeRooms("b1", 0, 0);
        placeRooms("t1", 0, 1);
        placeRooms("s1", 0, 2);
        placeRooms("c1", 0, 3);
        placeRooms("h1", 1, 3);
        placeRooms("k1", 1, 2);
        placeRooms("h2", 2, 2);
        placeRooms("l1", 2, 1);
        placeRooms("h3", 2, 0);
        placeRooms("h4", 3, 0);
        placeRooms("r1", 3, 1);
        placeRooms("p1", 3, 2);
        placeRooms("m1", 3, 3);
        placeRooms("g1", 2, 3);
    }

    //Method to add a room to the map with its coordinates
    public void placeRooms(String roomID, int x, int y) {
        roomPos.put(roomID, new int[]{x, y}); //Associate room ID with its position
    }

    //Method to change the player's position on the map
    public void changePlayerPos(int x, int y) {
        this.posX = posX + x;  //Update the player's x position
        this.posY = posY + y;  //Update the player's y position
    }

    //Method to add a room to the list of rooms on the map
    public void addRoom(Room room) {
        rooms.add(room); //Add the room to the list of rooms
    }

    //Method to get the current room the player is in
    public Room getCurrentRoom() {
        return room; //Return the current room object
    }

    //Method to set the current room by its ID
    public void setCurrentRoom(String roomId) {
        //Iterate through all rooms and set the one with the matching ID as the current room
        for (Room room : rooms) {
            if (room.getId().equals(roomId)) {
                this.room = room; //Set the current room
                break;  //Exit the loop once the room is found
            }
        }
    }

    //Method to display the map with the player's and rooms' positions
    public String displayMap() {
        //Iterate over each room and update the map with the room's position
        for (Room room : rooms) {
            int[] pos = roomPos.get(room.getId()); //Get the room's position
            if (pos != null) {
                //If the room is visible, mark it on the map with the first letter of the room ID
                if (room.getHidden() == false) {
                    map[pos[0]][pos[1]] = room.getId().toUpperCase().charAt(0); 
                }
            }
        }

        //Mark the player's position on the map with a '#'
        map[posX][posY] = '#';

        //Build the string representation of the map
        String mapBase = "";

        //Construct the map string line by line
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                mapBase += map[i][j] + " ";  //Append each cell to the map string
            }
            mapBase += "\n"; //New line after each row
        }
        return mapBase;  //Return the map string
    }

    /**
     * Returns a string representation of the map, including all rooms.
     *
     * @return a string describing the map and its rooms
     */
    @Override
    public String toString() {
        StringBuilder out = new StringBuilder("Map:\n");
        for (Room r : this.rooms) {
            out.append(r.toString()).append("\n");
        }
        return out.toString();
    }
}