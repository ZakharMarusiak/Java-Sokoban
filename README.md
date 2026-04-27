# Java-Sokoban
Java OOP Sokoban puzzle game with multiple levels, collision logic, and step tracking.

This project was created as part of my Object-Oriented Programming coursework during my HND in Computer Science.

## Project Overview

Sokoban is a puzzle game where the player must push crates onto designated target positions (diamonds) to complete each level.

The game includes multiple levels, step counting, level progression, player movement controls, and sprite-based visual rendering using Java Swing.

This project mainly focuses on OOP structure, game logic implementation, map handling, and player interaction.

## Features

* 6 playable levels
* WASD movement controls
* Step counter
* Current level indicator
* Level completion detection
* Reset current level with `R`
* Sprite-based game rendering
* Java Swing GUI
* Object-Oriented architecture

## Controls

| Key | Action              |
| --- | ------------------- |
| W   | Move Up             |
| A   | Move Left           |
| S   | Move Down           |
| D   | Move Right          |
| R   | Reset Current Level |

## Technologies Used

* Java
* Java Swing
* Object-Oriented Programming
* Eclipse IDE

## Project Structure

```text
src/
 └── sokoban/
      ├── Sokoban.java
      ├── SokobanGame.java
      ├── Map.java
      ├── MapElement.java
      ├── Coord.java
      ├── Crate.java
      ├── Diamond.java
      ├── Floor.java
      ├── Wall.java
      └── WarehouseKeeper.java

Res/
 ├── IMG/
 └── Maps/
```

## How to Run

### Compile

```bash
javac src/sokoban/*.java
```

### Run

```bash
java -cp src sokoban.Sokoban
```


## Testing

I tested the project manually by completing all available levels several times.

Special attention was given to:

* player movement logic
* crate pushing and collision handling
* situations where crates could get stuck near walls
* level reset functionality
* step counting accuracy
* level progression after completing maps
* Linux compatibility for map loading paths

## What I Learned

Through this project I learned and improved my understanding of:

* Java basics
* Object-Oriented Programming design
* Java Swing
* working with file paths and assets

## Future Improvements

Possible future improvements include:

* dynamic sprite scaling for different screen sizes
* better level completion UI
* level selection menu
* save/load progress system
* sound effects
* additional custom levels

## License

This project uses the MIT License.
