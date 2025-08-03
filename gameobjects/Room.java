package gameobjects;

import java.util.ArrayList;

/**
 * Represents a room in the game, which is a type of {@code GameObject}.
 * 
 * <p>
 * Rooms can have items, equipment, features, and exits. They also manage navigation
 * and interactions within the game world.
 * </p>
 */
public class Room extends GameObject {
    private ArrayList<Equipment> equipments; //List of equipment in the room
    private ArrayList<Item> items; //List of items in the room
    private ArrayList<Feature> features; //List of features in the room
    private ArrayList<Exit> exits; //List of exits from the room
    private ArrayList<Zombie> zombies; //List of zombies in the room

    //Default constructor
    public Room() {}

    //Parameterized constructor initializing room with its properties
    public Room(String id, String name, String description, boolean hidden) {
        super(id, name, description, hidden);
        this.equipments = new ArrayList<>();
        this.items = new ArrayList<>();
        this.features = new ArrayList<>();
        this.exits = new ArrayList<>();
        this.zombies = new ArrayList<>();
    }

    //Method to add a piece of equipment to the equipment inventory
    public void addEquipment(Equipment equipment) {
        equipments.add(equipment); //Add the equipment to the list of equipments
    }

    //Method to add an exit to the exits list
    public void addExit(Exit exit) {
        exits.add(exit); //Add the exit to the list of exits
    }

    //Method to add a feature to the features list
    public void addFeature(Feature feature) {
        features.add(feature); //Add the feature to the list of features
    }

    //Method to add a item to the item inventory
    public void addItem(Item item) {
        items.add(item); //Add the item to the list of items
    }

    //Method to add a zombie to the zombies list
    public void addZombie(Zombie zombie) {
        zombies.add(zombie); //Add the zombie to the list of zombies
    }

    //Get all objects
    public ArrayList<GameObject> getAll() {
        ArrayList<GameObject> everything = new ArrayList<>();
        everything.addAll(items);
        everything.addAll(equipments);
        everything.addAll(features);
        everything.addAll(exits);
        return everything;
    }

    //Method to get the description of the room
    @Override
    public String getDescription() {
        return description;
    }

    //Finds a piece of equipment in the room by its ID
    public Equipment getEquipment(String id) {
        for (Equipment eq : equipments) {
            if (eq.getId().equals(id)) {
                return eq; //Return the matching equipment
            }
        }
        return null; //Return null if no match is found
    }

    //Finds a specific piece of equipment in the room by its name
    public Equipment getEquipmentByName(String name) {
        for (Equipment eq : equipments) {
            if (eq.getName().split(" ")[0].toLowerCase().equals(name.split(" ")[0].toLowerCase())) {
                return eq; //Return the matching equipment
            }
        }
        return null; //Return null if no match is found
    }

    //Returns a copy of the equipment in the room
    public ArrayList<Equipment> getEquipments() {
        return equipments; //Return a new list of equipment
    }

    //Returns a zombie in the room
    public Zombie getZombie() {
        return zombies.get(0);
    }

    //Returns a list of zombies in the room
    public ArrayList<Zombie> getZombies() {
        return zombies;
    }

    //Returns an exit from the room using its ID
    public Exit getExit(String id) {
        for (Exit exit : exits) {
            if (exit.getId().equals(id)) {
                return exit; //Return the matching exit
            }
        }
        return null; //Return null if no match is found
    }

    //Returns a copy of the exits in the room
    public ArrayList<Exit> getExits() {
        return exits; //Return a new list of exits
    }

    //Returns a features from the room using its ID
    public Feature getFeature(String id) {
        for (Feature feature : features) {
            if (feature.getId().equals(id)) {
                return feature; //Return the matching feature
            }
        }
        return null; //Return null if no match is found
    }

    //Returns a feature from the room using its name
    public Feature getFeatureByName(String name) {
        for (Feature feature : features) {
            if (feature.getName().split(" ")[0].toLowerCase().equals(name)) {
                return feature;  //Return the matching feature
            }
        }
        return null; //Return null if no match is found 
    }

    //Returns a copy of the features in the room
    public ArrayList<Feature> getFeatures() {
        return features; //Return a new list of features
    }

    //Finds an item in the room by its ID
    public Item getItem(String id) {
        for (Item item : items) {
            if (item.getId().equals(id)) {
                return item; //Return the matching item
            }
        }
        return null; //Return null if no match is found
    }

    //Finds an item in the room by its name
    public Item getItemByName(String name) {
        for (Item item : items) {
            if (item.getName().split(" ")[0].toLowerCase().equals(name.split(" ")[0].toLowerCase())) {
                return item; //Return the matching item
            }
        }
        return null; //Return null if no match is found
    }

    //Returns a copy of the items in the room
    public ArrayList<Item> getItems() {
        return items; //Return a new list of items
    }

    //Returns the name of the room
    public String getName() {
        return name;
    }

    //Checks if the room has a specific piece of equipment by name
    public boolean hasEquipment(String name) {
        for (Equipment eq : equipments) {
            if (eq.getName().split(" ")[0].toLowerCase().equals(name)) {
                return true; //Return true if the equipment exists
            }
        }
        return false; //Return false if the equipment does not exist
    } 

    //Checks if the room has a specific item by name
    public boolean hasItem(String itemName) {
        for (Item item : items) {
            if (item.getName().split(" ")[0].toLowerCase().equals(itemName)) {
                return true; //Return true if the item exists
            }
        }
        return false; //Return false if the item does not exist
    }

    //Checks if the room has a specific item by ID
    public boolean hasItemByID(String itemID) {
        for (Item item : items) {
            if (item.getId().equals(itemID)) {
                return true; //Return true if the item exists
            }
        }
        return false; //Return false if the item does not exist
    }

    //Checks if the room has a specific piece of equipment by ID
    public boolean hasEquipmentByID(String eqID) {
        for (Equipment eq : equipments) {
            if (eq.getId().equals(eqID)) {
                return true; //Return true if the equipment exists
            }
        }
        return false; //Return false if the equipment does not exist
    }

    //Removes an item from the room by its name
    public void removeItem(String itemName) {
        items.remove(getItemByName(itemName));
    }

    //Removes a piece of equipment from the room by its name
    public void removeEquipment(String eqName) {
        equipments.remove(getEquipmentByName(eqName));
    }

    //Sets the description of the room
    @Override
    public void setDescription(String description) {
        this.description = description;
    }

    //Sets the name of the room
    @Override
    public void setName(String name) {
        this.name = name;
    }

    //Display room details, including its features, items, and equipment
    public String displayRoomDetails(Room room) {
        String out = "\nRoom: " + room.getName() + "\nDescription: " + room.getDescription() + "\n";
        if (!room.getFeatures().isEmpty()) {
            out += "Feature: " + room.getFeatures().get(0).getName() + " - " + room.getFeatures().get(0).getDescription() + "\n";
        }
        //Handle items in the room
        if (!room.getItems().isEmpty()) {
            if (room.getItems().size() > 1) {
                out += "Items:";
                for (Item item : room.getItems()) {
                    if (!item.getHidden()) {
                        out += "\n- " + item.getName() + " - " + room.getItems().get(0).getDescription() + "\n";
                    } else {
                        out += "\n- You have not yet discovered this item in this room \n";
                    }
                }
            } else {
                if (room.getItems().get(0).getHidden()) {
                    out += "Item: You have not yet discovered the item in this room \n";
                } else {
                    out += "Item: " + room.getItems().get(0).getName() + " - " + room.getItems().get(0).getDescription() + "\n";
                }
            }
        } else {
            out += "Items: There are no items in this room \n";
        }
        //Handle equipment in the room
        if (!room.getEquipments().isEmpty()) {
            if (room.getEquipments().size() > 1) {
                out += "Equipment:";
                for (Equipment eq : room.getEquipments()) {
                    if (!eq.getHidden()) {
                        out += "\n- " + eq.getName() + " - " + room.getEquipments().get(0).getDescription() + "\n";
                    } else {
                        out += "\n- You have not yet discovered this piece of equipment in this room \n";
                    }
                }
            } else {
                if (room.getEquipments().get(0).getHidden()) {
                    out += "Equipment: You have not yet discovered the piece of equipment in this room \n";
                } else {
                    out += "Equipment: " + room.getEquipments().get(0).getName() + " - " + room.getEquipments().get(0).getDescription() + "\n";
                }
            }
        } else {
            out += "Equipment: There are no pieces of equipment in this room \n";
        }
        //Handle exits from the room
        if (!room.getExits().isEmpty()) {
            out += "Exit: " + room.getExits().get(0).getDescription() + " in direction " + room.getExits().get(0).getName() + "\n";
        }
        return out;
    }

    //Display details of the exits in the room
    public String displayExitDetails(Room room) {
        return "\nExit: " + room.getExits().get(0).getDescription() + " in direction " + room.getExits().get(0).getName() + "\n";
    }

    //Look inside a container and reveal hidden objects
    public String lookContainer(Room room, Player player) {
        String out = "\nYou looked at the " + room.getFeatures().get(0).getName() + "... \n";
        if (!room.getEquipments().isEmpty()) {
            out += "You found: " + room.getEquipments().get(0).getName() + "\n";
            player.foundItem();
            room.getEquipments().get(0).setHidden(false);
        } else if (!room.getItems().isEmpty()) {
            out += "You found: " + room.getItems().get(0).getName() + "\n";
            player.foundItem();
            room.getItems().get(0).setHidden(false);
        } else {
            out += "There is nothing in here.\n";
        }
        return out;
    }

    //Look at a specific feature in the room
    public String lookFeature(Room room, Player player) {
        return room.getFeatures().get(0).getName() + " - " + room.getFeatures().get(0).getDescription();
    }

    /**
     * Returns a string representation of the room, including its contents and description.
     *
     * @return a string describing the room
     */
    @Override
    public String toString() {
        String out = "[" + id + "] Room: " + name + "\nDescription: " + description + "\nIn the room there is: ";
        for (Item i : this.items) {
            out += i + "\n";
        }
        for (Equipment e : this.equipments) {
            out += e + "\n";
        }
        for (Feature f : this.features) {
            out += f + "\n";
        }
        for (Exit e : this.exits) {
            out += e + "\n";
        }
        return out + "\n";
    }
}