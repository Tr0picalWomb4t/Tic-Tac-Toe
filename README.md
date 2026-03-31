# Tic-Tac-Toe
<p align="center">
  <img src="assets\gameplay.png" alt="Tic-Tac-Toe Gameplay" width="400"/>
</p>

🎮 **Tic-Tac-Toe** is a simple Java console game based on the classic 3x3 grid challenge.  
Two players take turns placing **X** and **O**, trying to complete a row, column, or diagonal before the opponent.

## 📦 Project Structure

- `src/` → Java source code  
- `bin/` → compiled files (.class)  
- `assets/` → images used in the README  
- `.vscode/` → Visual Studio Code configuration (if present)

## 🚀 How to Run the Game

1. Make sure you have **Java JDK installed** (Java 8 or higher).  
2. Open the project folder with your preferred IDE (for example VS Code or IntelliJ).  
3. Compile the Java sources:

```bash
javac -d bin src/*.java
```

4. Run the game:

```bash
java -cp bin Main
```

> If you use an IDE like VS Code or IntelliJ, you can simply **run the main file** directly from the editor.

## 💻 VS Code Tips

For a **better reading experience** of the inline comments in the source code, install the **Better Comments** extension.

> This extension is **not required** to run the game but makes the structured comments much more readable with color highlighting.

## 📌 Features

* Classic two-player *Tic-Tac-Toe* gameplay
* Console-based interface with simple board display
* Input validation for rows and columns
* Win detection for rows, columns, and diagonals
* Draw detection when the board is full

## 🎯 Future Goals

* Add replay option at the end of the match
* Improve console graphics and messages
* Add a single-player mode against a basic AI

## 📝 License

This project is open source and can be freely modified.