import java.util.Random;

public class TicTacToe {

    static char[][] board = new char[3][3];
    static char computerSymbol = 'O';

    public static void main(String[] args) {

        initializeBoard();
        computerMove();

        printBoard();
    }

    // Initialize board
    static void initializeBoard() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c] = '-';
            }
        }
    }

    // Print board
    static void printBoard() {
        System.out.println("-------------");
        for (int r = 0; r < 3; r++) {
            System.out.print("| ");
            for (int c = 0; c < 3; c++) {
                System.out.print(board[r][c] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    // UC5
    static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == '-';
    }

    // UC6
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // UC7
    static void computerMove() {

        Random rand = new Random();

        while (true) {

            int slot = rand.nextInt(9) + 1; // 1–9

            int row = (slot - 1) / 3;
            int col = (slot - 1) % 3;

            if (isValidMove(row, col)) {
                placeMove(row, col, computerSymbol);
                break;
            }
        }
    }
}