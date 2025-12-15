<p align="center">
  <img src="https://img.shields.io/badge/Greenfoot-3.1.0-00A86B?style=for-the-badge&logo=java&logoColor=white" alt="Greenfoot"/>
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java"/>
  <img src="https://img.shields.io/badge/Game-Arcade-FF4081?style=for-the-badge&logo=game&logoColor=white" alt="Arcade"/>
  <img src="https://img.shields.io/badge/Status-Complete-brightgreen?style=for-the-badge" alt="Status"/>
</p>

<h1 align="center">🎮 PAC-MAN - GREENFOOT EDITION</h1>

<p align="center">
  <strong>Classic Arcade Game Reimagined in Greenfoot</strong>
</p>

<p align="center">
  A faithful recreation of the legendary Pac-Man arcade game, developed using the Greenfoot educational game engine. Navigate through a maze, collect all the food pellets, and avoid the intelligent ghost enemy!
</p>

---

## 📸 Gameplay Screenshot

<p align="center">
  <img src="Screenshot 2025-12-15 074123.png" alt="Pac-Man Gameplay" width="600"/>
</p>

---

## 🎯 Game Overview

**PAC-MAN - GREENFOOT EDITION** is a classic maze chase game where players control the iconic yellow Pac-Man character. The objective is simple yet challenging: collect all food pellets scattered throughout the maze while avoiding the ghost enemy that actively hunts you down.

### Key Features

| Feature | Description |
|---------|-------------|
| 🟡 **Animated Player** | Directional indicators show which way Pac-Man is facing |
| 👻 **AI-Powered Ghost** | Intelligent pathfinding algorithm that chases the player |
| 🍊 **Collectible Food** | Orange pellets scattered throughout the maze |
| 🧱 **Maze System** | Grid-based maze with collision detection |
| 📊 **Score Tracking** | Real-time score display on screen |
| 🏆 **Win/Lose States** | Complete game flow with victory and game over screens |

---

## 🎮 Controls

| Key | Action |
|-----|--------|
| <kbd>↑</kbd> | Move Up |
| <kbd>↓</kbd> | Move Down |
| <kbd>←</kbd> | Move Left |
| <kbd>→</kbd> | Move Right |

---

## 🏗️ Project Architecture

```
PAC MAN - GREENFOOT/
├── 📄 MyWorld.java      # World setup & maze generation
├── 📄 Player.java       # Pac-Man player controller
├── 📄 Enemy.java        # Ghost AI with pathfinding
├── 📄 Food.java         # Collectible pellet actor
├── 📄 Wall.java         # Maze wall blocks
├── 📁 images/           # Game sprites (if any)
├── 📁 sounds/           # Audio files (if any)
└── 📄 project.greenfoot # Greenfoot project config
```

---

## 🧠 Technical Implementation

### Maze Generation System
The maze is defined using a **string-based map system** where each character represents a different game element:

```
# = Wall
. = Food Pellet
P = Player Spawn
E = Enemy Spawn
```

This makes level design intuitive and easily modifiable.

### Ghost AI Algorithm
The enemy ghost uses an **intelligent pathfinding system**:
- Evaluates all 4 cardinal directions at each intersection
- Calculates distance to player from each potential move
- Implements **U-Turn penalty** to prevent jittery movement
- Moves towards the direction that minimizes distance to player

### Collision System
- **Wall Collision**: Uses `isTouching()` with position rollback for smooth movement
- **Food Collection**: `getOneIntersectingObject()` for efficient pellet detection
- **Enemy Detection**: Touch-based collision triggers game over

---

## 🚀 How to Run

### Prerequisites
- [Greenfoot IDE](https://www.greenfoot.org/download) (Version 3.1.0 or higher)
- Java JDK 8 or higher

### Steps
1. Download and install Greenfoot IDE
2. Clone or download this project
3. Open the project folder in Greenfoot (`File > Open...`)
4. Click the **Run** button to start the game

---

## 🛠️ Tech Stack

<p align="center">
  <img src="https://img.shields.io/badge/Greenfoot-IDE-00A86B?style=flat-square&logo=java" alt="Greenfoot"/>
  <img src="https://img.shields.io/badge/Java-Language-ED8B00?style=flat-square&logo=openjdk" alt="Java"/>
  <img src="https://img.shields.io/badge/OOP-Paradigm-blue?style=flat-square" alt="OOP"/>
  <img src="https://img.shields.io/badge/2D-Graphics-purple?style=flat-square" alt="2D Graphics"/>
</p>

| Technology | Purpose |
|------------|---------|
| **Java** | Core programming language |
| **Greenfoot 3.1.0** | Game development framework |
| **OOP Principles** | Class-based actor system |
| **GreenfootImage API** | Procedural sprite generation |
| **Greenfoot Actor System** | Game entity management |

---

## 📋 Class Breakdown

### `MyWorld.java`
> **World Controller** - Manages game initialization and maze generation
- Creates 600x400 pixel game world
- Parses string-based maze map
- Spawns all game actors at correct positions
- Sets render order for proper layering

### `Player.java`
> **Player Controller** - Handles Pac-Man movement and interactions
- Arrow key input handling
- Wall collision with position rollback
- Food collection with score tracking
- Dynamic sprite updates based on direction
- Win condition detection

### `Enemy.java`
> **AI Controller** - Manages ghost behavior and pathfinding
- Grid-aligned movement system
- Distance-based direction selection
- U-Turn penalty algorithm
- Player collision detection (Game Over trigger)

### `Food.java`
> **Collectible Actor** - Orange pellet that increases score
- Procedurally generated sprite
- Passive actor (waits to be collected)

### `Wall.java`
> **Obstacle Actor** - Maze barrier blocks
- 25x25 pixel dark gray blocks
- Collision boundary for player and enemy

---

## 🎨 Visual Design

All game sprites are **procedurally generated** using the `GreenfootImage` API:

| Actor | Design |
|-------|--------|
| **Pac-Man** | 20px yellow circle with directional mouth indicator |
| **Ghost** | 20px red ghost with white/blue animated eyes |
| **Food** | 10px orange pellet centered in cell |
| **Wall** | 25px dark gray block with black border |
| **Background** | Solid black for classic arcade aesthetic |

---

## 📊 Game Specifications

| Parameter | Value |
|-----------|-------|
| World Size | 600 × 400 pixels |
| Cell Size | 25 × 25 pixels |
| Grid Dimensions | 24 × 16 cells |
| Player Speed | 2 pixels/frame |
| Enemy Speed | 1 pixel/frame |
| Simulation Speed | 50 |

---

## 🏆 Game States

```mermaid
graph LR
    A[Start Game] --> B[Playing]
    B --> C{All Food Collected?}
    C -->|Yes| D[🏆 YOU WIN!]
    C -->|No| E{Touched Ghost?}
    E -->|Yes| F[💀 GAME OVER]
    E -->|No| B
```

---

## 📝 Version History

| Version | Date | Changes |
|---------|------|---------|
| 1.0.0 | Dec 2025 | Initial release with core gameplay |

---

## 👨‍💻 Author

Created with ❤️ using **Greenfoot IDE**

---

## 📜 License

This project is open source and available for educational purposes.

---

<p align="center">
  <strong>🎮 Have fun playing PAC-MAN! 🎮</strong>
</p>
