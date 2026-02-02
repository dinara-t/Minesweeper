# Minesweeper (Java Console)

A console-based implementation of the classic **Minesweeper** game written in **Java**.  
The project recreates core Minesweeper mechanics with configurable grid size, cascade reveal logic, and unit-tested game logic.

---

## Features

- Console-based gameplay
- Default **10×10 grid with 10 mines**
- Customisable grid size and mine count at startup
- Coordinate input using **row col** (e.g. `3 7`)
- Displays numbers **0–8** based on adjacent mines
- Cascade reveal of empty cells
- Win and loss detection
- Grid re-rendered after every move

---

## How to Run

```bash
javac -d out src/com/example/**/*.java
java -cp out com.example.Main
At startup:

Press Enter for default grid

Or enter: rows cols mines

Testing
Includes JUnit 5 tests covering:
Correct mine placement count
Unique mine positions
Accurate adjacent mine counts
Cascade reveal behaviour
Safe cell reveal logic
Tests use seeded Random values for deterministic results.

Structure
src/com/example/
  ├── Main.java
  └── GameComponents/
      ├── Board.java
      ├── Cell.java
      └── Coord.java
test/
  └── BoardTest.java
```
