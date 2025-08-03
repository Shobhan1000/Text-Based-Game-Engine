package gameobjects;

import java.util.ArrayList;

/**
 * Represents the player in the game, including their name, inventory, and equipment.
 * 
 * <p>
 * The player can carry items and equipment, interact with the game world, and perform
 * actions using their inventory or equipment.
 * </p>
 */
public class Player {
    private String name; //The player's name
    private ArrayList<Equipment> eqinventory; //List of equipment the player has
    private ArrayList<Item> itemInventory; //List of items the player has
    private int score; //The player's score
    private int health; //The player's health

    //Default constructor
    public Player(){}

    //Constructor that initializes the player
    public Player(String name) {
        this.name = name; //Assign player's name
        this.eqinventory = new ArrayList<>(); //Initialize empty equipment inventory
        this.itemInventory = new ArrayList<>(); //Initialize empty item inventory
        this.score = -1; //Initial score set to -1
        this.health = 100; //Initial health set to 100
    }

    //Reduces player's health when a riddle is failed
    public void failRiddle() {
        health -= 10;  //Deduct 10 from health
    }

    //Returns the player's current health
    public int getHealth() {
        return health;
    }

    //Deducts a point when a player visits a room
    public void visitRoom() {
        score -= 1;  //Deduct 1 point from the score
    }

    //Increases the score when a puzzle is solved
    public void solvePuzzle() {
        score += 10;  //Add 10 points to the score
    }

    //Increases the score when a riddle is solved
    public void solveRiddle() {
        score += 20;  //Add 20 points to the score
    }

    //Increases the score when the player finds an item
    public void foundItem() {
        score += 1;  //Add 1 point to the score
    }

    //Increases the score when the player combines items
    public void combineItems() {
        score += 2;  //Add 2 points to the score
    }

    //Returns the player's current score
    public int getScore() {
        return score;
    }

    //Adds a piece of equipment to the player's inventory
    public void addEquipment(Equipment equipment) {
        eqinventory.add(equipment);  //Add the equipment to the equipment inventory
    }

    //Adds an item to the player's inventory
    public void addItem(Item item) {
        itemInventory.add(item);  //Add the item to the inventory
    }

    //Removes an item from the inventory by its name
    public void removeItem(String itemName) {
        itemName = itemName.toLowerCase(); //Convert name to lowercase for case-insensitive comparison
        for (int i = 0; i < itemInventory.size(); i++) {
            Item item = itemInventory.get(i);
            if (item.getName().split(" ")[0].toLowerCase().equals(itemName)) {
                itemInventory.remove(i); //Remove the matching item
                i--; //Adjust index after removal
            }
        }
    }

    //Removes a piece of equipment from the equipment inventory by its name
    public void removeEquipment(String eqName) {
        eqName = eqName.toLowerCase(); //Convert name to lowercase for case-insensitive comparison
        for (int i = 0; i < eqinventory.size(); i++) {
            Equipment eq = eqinventory.get(i);
            if (eq.getName().split(" ")[0].toLowerCase().equals(eqName)) {
                eqinventory.remove(i); //Remove the matching equipment
                i--; //Adjust index after removal
            }
        }
    }

    //Removes a piece of equipment from the equipment inventory by its ID
    public void removeEquipmentByID(String eqID) {
        eqID = eqID.toLowerCase(); //Convert ID to lowercase for case-insensitive comparison
        for (int i = 0; i < eqinventory.size(); i++) {
            Equipment eq = eqinventory.get(i);
            if (eq.getId().split(" ")[0].toLowerCase().equals(eqID)) {
                eqinventory.remove(i); //Remove the matching equipment
                i--; //Adjust index after removal
            }
        }
    }

    //Returns a copy of the player's equipment inventory
    public ArrayList<Equipment> getEquipment() {
        return new ArrayList<>(this.eqinventory); //Return a new list of equipment
    }

    //Finds a specific piece of equipment by its name
    public Equipment getEquipment(String equipmentName) {
        for (Equipment eq : eqinventory) {
            if (eq.getName().split(" ")[0].toLowerCase().equals(equipmentName.split(" ")[0].toLowerCase())) {
                return eq; //Return the matching equipment
            }
        }
        return null; //Return null if no match is found
    }

    //Returns a copy of the player's item inventory
    public ArrayList<Item> getInventory() {
        return new ArrayList<>(this.itemInventory); //Return a new list of items
    }

    //Finds an item in the inventory by its name
    public Item getItem(String itemName) {
        for (Item item : itemInventory) {
            if (item.getName().split(" ")[0].toLowerCase().equals(itemName.split(" ")[0].toLowerCase())) {
                return item; //Return the matching item
            }
        }
        return null; //Return null if no match is found
    }

    //Finds an item in the inventory by its ID
    public Item getItemByID(String itemID) {
        for (Item item : itemInventory) {
            if (item.getId().equals(itemID)) {
                return item; //Return the matching item
            }
        }
        return null; //Return null if no match is found
    }

    //Finds a piece of equipment in the inventory by its ID
    public Equipment getEquipmentByID(String eqID) {
        for (Equipment eq : eqinventory) {
            if (eq.getId().equals(eqID)) {
                return eq; //Return the matching equipment
            }
        }
        return null; //Return null if no match is found
    }

    //Returns the player's name
    public String getName() {
        return name;
    }

    //Checks if the player has a specific piece of equipment by name
    public boolean hasEquipment(String equipmentName) {
        for (Equipment equipment : eqinventory) {
            if (equipment.getName().split(" ")[0].toLowerCase().equals(equipmentName.split(" ")[0].toLowerCase())) {
                return true; //Return true if the equipment exists
            }
        }
        return false; //Return false if the equipment does not exist
    }

    //Checks if the player has a specific item by name
    public boolean hasItem(String itemName) {
        for (Item item : itemInventory) {
            if (item.getName().split(" ")[0].toLowerCase().equals(itemName.split(" ")[0].toLowerCase())) {
                return true; //Return true if the item exists
            }
        }
        return false; //Return false if the item does not exist
    }

    //Checks if the player has a specific item by ID
    public boolean hasItemByID(String itemID) {
        for (Item item : itemInventory) {
            if (item.getId().equals(itemID)) {
                return true; //Return true if the item exists
            }
        }
        return false; //Return false if the item does not exist
    }

    //Checks if the player has a specific piece of equipment by ID
    public boolean hasEquipmentByID(String eqID) {
        for (Equipment eq : eqinventory) {
            if (eq.getId().equals(eqID)) {
                return true; //Return true if the equipment exists
            }
        }
        return false; //Return false if the equipment does not exist
    }

    //Sets the player's current room in the map
    public void setcurrentRoom(Room currentRoom, Map map) {
        map.setCurrentRoom(currentRoom.getId()); //Update the current room in the map
    }

    //Gets the player's current room from the map
    public Room getcurrentRoom(Map map) {
        return map.getCurrentRoom(); //Return the current room from the map
    }

    //Displays the player's item inventory in a readable format
    public String displayItemInventory() {
        StringBuilder out = new StringBuilder("\nInventory:\n");  //Initialize inventory display string
        for (Item i : this.itemInventory) {
            out.append("- ").append(i.getName()).append(" - ").append(i.getDescription()).append("\n");
        }
        return out.toString(); //Return the formatted inventory string
    }

    //Displays the player's equipment inventory in a readable format
    public String displayEquipmentInventory() {
        StringBuilder out = new StringBuilder("\nEquipment:\n"); //Initialize equipment display string
        for (Equipment e : this.eqinventory) {
            out.append("- ").append(e.getName()).append(" - ").append(e.getDescription()).append("\n");
        }
        return out.toString(); //Return the formatted equipment string
    }

    /**
     * Returns a string representation of the player's current state, including their name,
     * inventory, and equipment descriptions.
     *
     * @return a string describing the player, their inventory, and equipment
     */
    @Override
    public String toString() {
        StringBuilder out = new StringBuilder("\nPlayer Name: " + this.name + "\n");
        out.append(displayItemInventory() + displayEquipmentInventory() + "\nHealth: " + String.valueOf(health) + "\n");
        return out.toString();
    }
}