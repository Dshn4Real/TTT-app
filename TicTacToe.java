import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {

        int slot = getUserSlot();

        int[] position = convertSlotToPosition(slot);

        System.out.println("Slot entered: " + slot);
        System.out.println("Row: " + position[0] + ", Column: " + position[1]);
    }

    // UC3
    static int getUserSlot() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a slot number (1-9): ");
        return scanner.nextInt();
    }

    // UC4
    static int[] convertSlotToPosition(int slot) {

        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;

        return new int[]{row, col};
    }
}