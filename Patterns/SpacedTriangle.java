package Patterns;

public class SpacedTriangle {
    public static void main(String[] args) {
        int rows = 5; // total number of rows

        for (int i = 1; i <= rows; i++) {
            // print leading spaces
            for (int s = 1; s <= rows - i; s++) {
                System.out.print("  "); // two spaces for alignment
            }

            // print pattern for the current row
            for (int j = 1; j <= i; j++) {
                if (i >= 3 && j == i - 1) {
                    System.out.print("- ");
                } else {
                    System.out.print("* ");
                }
            }

            System.out.println();
        }
    }
}
