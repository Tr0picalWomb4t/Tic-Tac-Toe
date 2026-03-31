import java.util.Scanner;

public class Main {

    /**
     * The function allows two players to play a game of Tic-Tac-Toe by taking turns to input their
     * moves and determines the winner or a draw based on the game board state.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };

        char currentPlayer = 'X';
        boolean gameOver = false;
        int moves = 0;

        while (!gameOver) {
            printBoard(board);

            int row;
            int col;

            // Get valid input for row and column from the current player
            while (true) {
                System.out.print("\nPlayer " + currentPlayer + " - row (1-3): ");
                while (!sc.hasNextInt()) {
                    System.out.println("Please enter a valid number.");
                    sc.next();
                }
                row = sc.nextInt() - 1;  // Convert 1-based input to 0-based array index

                System.out.print("Player " + currentPlayer + " - column (1-3): ");
                while (!sc.hasNextInt()) {
                    System.out.println("Please enter a valid number.");
                    sc.next();
                }
                col = sc.nextInt() - 1;  // Convert 1-based input to 0-based array index

                if (row < 0 || row > 2 || col < 0 || col > 2) {
                    System.out.println("Coordinates are out of bounds. Use values from 1 to 3.");
                } else if (board[row][col] != ' ') {
                    System.out.println("That square is already occupied.");
                } else {
                    break;
                }
            }

            // Place the player's mark on the board
            board[row][col] = currentPlayer;
            moves++;

            // Check for win or draw condition
            if (checkWin(board, currentPlayer)) {
                printBoard(board);
                System.out.println("\nPlayer " + currentPlayer + " wins!");
                gameOver = true;
            } else if (moves == 9) {
                printBoard(board);
                System.out.println("\nIt's a draw!");
                gameOver = true;
            } else {
                // Switch to the other player
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }

        sc.close();
    }

    /**
     * The function `printBoard` prints a 3x3 tic-tac-toe board represented by a 2D char array.
     * 
     * @param board A 2D char array representing a tic-tac-toe board.
     */
    public static void printBoard(char[][] board) {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.print(" ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2) System.out.print(" | ");
            }
            System.out.println();
            if (i < 2) {
                System.out.println("---+---+---");
            }
        }
    }

    /**
     * The function `checkWin` in Java checks if a player with a specific symbol has won in a
     * tic-tac-toe game represented by a 3x3 board.
     * 
     * @param board The `board` parameter is a 2D array representing the Tic-Tac-Toe board. Each
     * element in the array corresponds to a cell on the board and contains either 'X', 'O', or ' '
     * (empty). The board is a 3x3 grid where players place their
     * @param symbol The `symbol` parameter in the `checkWin` method represents the player symbol
     * (either 'X' or 'O') that we are checking for a win condition on the Tic-Tac-Toe board. The
     * method checks if the specified symbol has won the game by examining the rows, columns,
     * @return The method `checkWin` returns a boolean value. It returns `true` if the specified symbol
     * has won the game on the given board configuration, and `false` otherwise.
     */
    public static boolean checkWin(char[][] board, char symbol) {
        // Check rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) {
                return true;
            }
        }

        // Check columns
        for (int i = 0; i < 3; i++) {
            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol) {
                return true;
            }
        }

        // Check main diagonal (top-left to bottom-right)
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
            return true;
        }

        // Check anti-diagonal (top-right to bottom-left)
        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) {
            return true;
        }

        return false;
    }
}