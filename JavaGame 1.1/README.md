# JavaGame

Simple 2D Java game (minimal engine) demonstrating entity movement, rendering, and input handling.

## Project Overview

- **Language:** Java
- **Purpose:** Educational/demo game to show basic game loop, rendering and keyboard input handling.
- **Run target:** `Main` (entry point in `src/Main.java`)

## Features

- Simple player entity movement
- Keyboard controls (WASD)
- Sprite assets stored under `Assets/`

## Project Structure

- `src/` : Java source files
  - `Main.java` : Program entry point
  - `Entity/` : Game entity classes (`Player.java`, `Chicken.java`, `BaseEntity.java`)
  - `Game/` : Game framework classes (`DisplayArea.java`, `GameLoop.java`, `GamePanel.java`, `InputHandling.java`)
- `Assets/` : Sprite images used by the game (`playerSprite/`, `chickenSprite/`)

## Controls

- **W**: Move up
- **A**: Move left
- **S**: Move down
- **D**: Move right

Console messages are printed when movement starts/stops (useful for debugging).

## Requirements

- Java Development Kit (JDK) 8 or newer installed and `java`/`javac` available on `PATH`.

## Build & Run (terminal)

From the project root, you can compile all `.java` files and run the game with these commands:

```zsh
# create output directory
mkdir -p out

# compile all Java sources (works on macOS / Linux)
find src -name "*.java" -print | xargs javac -d out

# run the game
java -cp out Main
```

If you prefer an IDE, open the project folder (for example in IntelliJ IDEA) and mark `src/` as the sources root, then run `Main`.

## Notes

- Keep the working directory at the project root when running the game so that asset paths (under `Assets/`) resolve correctly.
- Input is handled through Swing `InputMap`/`ActionMap` in `Game/InputHandling.java`.

## Contributing

- Feel free to open issues or submit pull requests. Suggestions:
  - Add animations and collision detection
  - Improve asset loading and scaling
  - Add sound effects and a simple menu

## License

This project currently has no explicit license. If you want one added, tell me which license you prefer and I can add it.
