# Build Your Own World (BYOW) — CS61B Project 3

This project is a procedurally generated 2D tile-based world built for UC Berkeley’s CS61B course. It spans both parts of the assignment:
- **Project 3A:** World generation with deterministic randomness
- **Project 3B:** Interactivity, saving, HUD features, and ambition extensions

I implemented the required features along with the following ambition extras:
✅ Line of Sight  
✅ Music / Audio  
✅ Saving & Loading

---

## 🚀 Features

### ✅ Core World Generation (3A)
- Seed-based procedural generation using `java.util.Random`
- Rooms and hallways carved into a `TETile[][]` grid
- Fully connected worlds with no isolated areas
- Visually distinct walls, floors, and empty tiles
- Minimal dead space (≈50%+ world fill)

### ✅ Interactivity & Gameplay (3B)
- WASD avatar movement
- Heads-up display (HUD) for tile info
- Seed entry via the main menu
- Renderer powered by the CS61B Tile Engine
- Game logic handled through keyboard input

### ✅ Save & Load
- Save by typing `:Q`
- Load by selecting `L` on the main menu
- Exactly restores previous world and avatar state

### ✅ Ambition Features Implemented
**1. Line of Sight**  
Only tiles within the avatar's visibility radius are shown. Can be toggled during play.

**2. Music**  
Background music and/or sound effects are incorporated using bundled audio assets.

**3. Saves**  
Fully functional save/load system that matches the spec and checkoff requirements.

---

## 🗂️ Project Structure
