# Minesweeper (Java Console)

A console-based implementation of the classic **Minesweeper** game written in **Java**.  
This project focuses on building clean, testable game logic from scratch using object-oriented design principles. It recreates core Minesweeper mechanics including mine placement, cascade reveal logic, flagging functionality, and win/loss detection — all backed by deterministic unit tests.

---

## Features

- Console-based gameplay
- Default **10×10 grid with 10 mines**
- Customisable grid size and mine count at startup
- Coordinate input using **row col** (e.g. `3 7`)
- Flag/unflag cells using f row col
- Confirmation prompt when revealing a flagged cell
- User feedback when attempting to reveal an already revealed cell
- Displays numbers **0–8** based on adjacent mines
- Cascade reveal of empty cells
- Win and loss detection
- Grid re-rendered after every move
- Deterministic mine placement using seeded Random for testing

---

## How to Run

```bash
mvn compile
mvn exec:java
```

or

```bash
javac -d out src/com/example/**/*.java
java -cp out com.example.Main
At startup:
```

At startup:

- Press Enter for default grid (10 10 10)
- Or enter: rows cols mines

During gameplay:

- row col → reveal
- f row col → flag/unflag
- quit → exit

## Testing

- The project includes JUnit 5 tests covering:
- Correct mine placement count
- Unique mine positions
- Accurate adjacent mine counts
- Cascade reveal behaviour
- Safe cell reveal logic
- Flag toggling behaviour
- Prevention of revealing flagged cells
- Prevention of flagging revealed cells
  Tests use seeded Random values to ensure deterministic behaviour.

Run tests with:

```bash
mvn test
```

## Architecture & Design

The project is structured using clear separation of responsibilities:

- Board — core game logic (mine placement, reveal logic, cascade algorithm)
- Cell — individual cell state (mine, revealed, flagged)
- Coord — immutable coordinate representation
- Main — console input/output and user interaction
- BoardTest — unit tests for deterministic logic validation

Game logic is intentionally isolated from console interaction to allow proper unit testing.

## Learning Experience

This project was designed as a backend-focused exercise to strengthen:

### Object-Oriented Design

- Encapsulation of cell state
- Separation between domain logic and UI layer
- Clear method responsibilities
- Immutable coordinate handling

### Algorithmic Thinking

- 8-direction neighbour traversal
- Breadth-first search (BFS) for cascade reveal
- Efficient mine placement without duplication
- Boundary and edge-case handling

### Defensive Programming

- Input validation
- Guard clauses for invalid operations
- Preventing illegal state transitions (e.g., revealing flagged cells)

### Test-Driven Development Principles

- Deterministic mine placement via seeded Random
- Isolated unit testing of game logic
- Validation of edge cases and rule enforcement

### Clean Code Practices

- Small, focused methods
- Descriptive naming
- Clear control flow
- Avoiding side effects in core logic
