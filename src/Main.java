import java.util.Scanner;

public class Main {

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

            while (true) {
                System.out.print("\nPlayer " + currentPlayer + " - row (1-3): ");
                while (!sc.hasNextInt()) {
                    System.out.println("Please enter a valid number.");
                    sc.next();
                }
                row = sc.nextInt() - 1;

                System.out.print("Player " + currentPlayer + " - column (1-3): ");
                while (!sc.hasNextInt()) {
                    System.out.println("Please enter a valid number.");
                    sc.next();
                }
                col = sc.nextInt() - 1;

                if (row < 0 || row > 2 || col < 0 || col > 2) {
                    System.out.println("Coordinates are out of bounds. Use values from 1 to 3.");
                } else if (board[row][col] != ' ') {
                    System.out.println("That square is already occupied.");
                } else {
                    break;
                }
            }

            board[row][col] = currentPlayer;
            moves++;

            if (checkWin(board, currentPlayer)) {
                printBoard(board);
                System.out.println("\nPlayer " + currentPlayer + " wins!");
                gameOver = true;
            } else if (moves == 9) {
                printBoard(board);
                System.out.println("\nIt's a draw!");
                gameOver = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }

        sc.close();
    }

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

    public static boolean checkWin(char[][] board, char symbol) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) {
                return true;
            }
            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol) {
                return true;
            }
        }

        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
            return true;
        }

        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) {
            return true;
        }

        return false;
    }
}