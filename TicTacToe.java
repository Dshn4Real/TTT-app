import java.util.Random;

public class TicTacToe {

    // UC1: Board
    static char[][] board = new char[3][3];

    // UC2: Game state variables
    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;

    public static void main(String[] args) {

        // UC1
        initializeBoard();
        printBoard();

        // UC2
        tossAndAssignSymbols();
        displayTossResult();
    }

    // =========================
    // UC1: Initialize Board
    // =========================
    static void initializeBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '-';
            }
        }
    }

    // =========================
    // UC1: Print Board
    // =========================
    static void printBoard() {
        System.out.println("-------------");

        for (int row = 0; row < 3; row++) {
            System.out.print("| ");

            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " | ");
            }

            System.out.println();
            System.out.println("-------------");
        }
    }

    // =========================
    // UC2: Toss + Assign Symbols
    // =========================
    static void tossAndAssignSymbols() {

        Random rand = new Random();
        int toss = rand.nextInt(2); // 0 or 1

        if (toss == 0) {
            isHumanTurn = true;
            humanSymbol = 'X';
            computerSymbol = 'O';
        } else {
            isHumanTurn = false;
            humanSymbol = 'O';
            computerSymbol = 'X';
        }
    }

    // =========================
    // UC2: Display Toss Result
    // =========================
    static void displayTossResult() {

        if (isHumanTurn) {
            System.out.println("\nYou won the toss!");
            System.out.println("You are '" + humanSymbol + "'");
            System.out.println("Computer is '" + computerSymbol + "'");
            System.out.println("You will play first.");
        } else {
            System.out.println("\nComputer won the toss!");
            System.out.println("You are '" + humanSymbol + "'");
            System.out.println("Computer is '" + computerSymbol + "'");
            System.out.println("Computer will play first.");
        }
    }
}