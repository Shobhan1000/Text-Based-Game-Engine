## Text-Based Game Engine

A lightweight Java engine for creating and running text-based adventure games.
Define your world in a simple script file, then play interactively via the command line.

## Project Structure
```bash
Text-Based-Game-Engine/
├─ commands/        # supported player commands (look, go, take, use, etc.)
├─ gameobjects/     # objects and entities that exist in the game world
├─ parser/          # input parsing logic
├─ utils/           # helper methods & utilities
├─ Game.java        # main entry point
├─ game.txt         # sample game definition file
```

## Getting Started
Prerequisites
- Java SDK 8 or later
- Any IDE or terminal with javac & java

Installation
```bash
git clone https://github.com/Shobhan1000/Text-Based-Game-Engine.git
cd Text-Based-Game-Engine
```

Run
```bash
javac Game.java
java Game
```

## Example Gameplay

The engine loads game.txt and lets you explore the defined world.

Example session:

```bash
Welcome to the Text-Based Game Engine!

> look
You are in a dark cave. The air smells damp. There is a torch here.

> take torch
You picked up the torch.

> go north
You walk into a narrow corridor.

> use torch
The torch lights up the room, revealing ancient markings on the wall.
```

## How to Create Your Own Game

1. Copy game.txt as a template
2. Define rooms with names and descriptions
3. List connections (north, south, east, west) between rooms
4. Add objects and their properties
5. Write interactions (e.g. which commands work on which objects)

The parser handles player input and matches it to your game definitions.

## Roadmap

- Save/load game state
- More advanced parser (synonyms, natural language input)
- Inventory system with limits
- Puzzle/quest scripting support
- Export compiled games for distribution

## Contributing

Contributions are welcome!

1. Fork the repo
2. Create a branch (feature/my-feature)
3. Commit and push your changes
4. Open a pull request