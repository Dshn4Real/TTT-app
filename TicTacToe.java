public class TicTacToe {

    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    public static void main(String[] args) {

        while (!gameOver) {

            if (isHumanTurn) {
                System.out.println("Human's Turn");
                // (Later: take input + place move)
            } else {
                System.out.println("Computer's Turn");
                // (Later: computer move)
            }

            // Simulate condition to stop loop (temporary for UC8)
            gameOver = true;

            // Switch turn
            isHumanTurn = !isHumanTurn;
        }

        System.out.println("Game Over");
    }
}