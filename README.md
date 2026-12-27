# 🎮 Tic Tac Toe

A Java-based Tic Tac Toe game developed using **Java Swing**, featuring two different game modes: Single Player against an AI opponent and Two Player for local multiplayer gameplay.

The project provides a graphical user interface (GUI), interactive gameplay, automatic win and draw detection, and the ability to restart or return to the main menu after each game.

## ✨ Features

### 1. Main Menu
- Graphical main menu with a custom Tic Tac Toe background image.
- Two game mode options:
  - Single Player
  - Two Player
- Opens the selected game mode in a separate window.
- Main menu closes when a game mode is selected.

### 2. Single Player Mode
- Play against an AI opponent.
- Player uses **X**, while the AI uses **O**.
- AI decision-making is implemented using the **Minimax Algorithm**.
- AI evaluates possible moves and selects the optimal move.
- Prioritizes winning as quickly as possible and delays unavoidable losses.
- AI cannot be defeated when playing optimally.

### 3. Two Player Mode
- Local multiplayer gameplay on the same computer.
- Two players take turns using X and O.
- Random selection of the starting player.
- Automatic turn switching after each move.

### 4. Game Logic
- Detects all eight possible winning combinations.
- Highlights winning combinations in green.
- Automatically detects draw conditions.
- Prevents additional moves after the game ends.
- Displays appropriate messages for winning, losing, and drawing.

### 5. Game Restart and Navigation
- Displays a confirmation dialog after a game finishes.
- Selecting **Yes** starts a new game in the same mode.
- Selecting **No** returns to the main menu.

## 🧠 AI Implementation

The Single Player mode uses the **Minimax Algorithm**, a recursive decision-making algorithm commonly used in two-player games.

The algorithm evaluates possible game states by considering both players' optimal moves.

- **Maximizing Player (O):** The AI attempts to maximize its score.
- **Minimizing Player (X):** The algorithm assumes the human player will minimize the AI's score.
- **Winning Score:** +10
- **Losing Score:** -10
- **Draw Score:** 0

The algorithm also considers the search depth to prioritize faster victories and delay unavoidable defeats.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **GUI Framework:** Java Swing
- **Layout Management:** BorderLayout, GridLayout, GridBagLayout
- **Event Handling:** ActionListener
- **AI Algorithm:** Minimax
- **Multithreading / GUI Scheduling:** Swing Timer

## 📁 Project Structure

```text
Tic Tac Toe/
│
├── src/
│   ├── Main.java
│   ├── single_player.java
│   ├── two_player.java
│   └── TicTacToe.PNG
│
├── out/
│
└── README.md
```

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK 8 or later).
- Java-compatible IDE such as IntelliJ IDEA, Eclipse, or NetBeans.

### Installation

1. Clone the repository:

```bash
git clone <repository-url>
```

2. Open the project in your preferred Java IDE.

3. Make sure the background image `TicTacToe.PNG` is available in the `src` directory.

4. Compile the Java source files.

```bash
javac -d out src/*.java
```

5. Run the application:

```bash
java -cp out Main
```

**Note:** The source files must have compatible public class names. If the Two Player class is declared `public class player`, its filename must be `player.java`. If your file is named `two_player.java`, update the class declaration and the corresponding constructor and references accordingly.

## 🎯 Learning Objectives

This project demonstrates practical implementation of:

- Object-Oriented Programming (OOP) concepts in Java.
- GUI development using Java Swing.
- Event-driven programming.
- Conditional logic and game-state management.
- Recursive algorithms.
- Artificial Intelligence fundamentals through Minimax.
- Handling user interactions and application navigation.

## 🔮 Future Improvements

- Alpha-Beta Pruning to optimize the Minimax algorithm.
- Difficulty selection for AI opponents.
- Score tracking and match history.
- Improved animations and visual effects.
- Sound effects for player moves and winning events.
- Better responsive GUI design.

## 👨‍💻 Author

**Muhtasim Rayien**  
Department of Computer Science and Engineering  
Jahangirnagar University

---

*Developed as a Java Swing project to explore GUI programming, game logic, and basic Artificial Intelligence.*
