package Cryptograpgy;

import java.util.Scanner;

public class DES_SBox {

    // S-Box 1
    private static final int[][] S1 = {
            {14, 4, 13, 1, 2, 15, 11, 8, 3, 10, 6, 12, 5, 9, 0, 7},
            {0, 15, 7, 4, 14, 2, 13, 1, 10, 6, 12, 11, 9, 5, 3, 8},
            {4, 1, 14, 8, 13, 6, 2, 11, 15, 12, 9, 7, 3, 10, 5, 0},
            {15, 12, 8, 2, 4, 9, 1, 7, 5, 11, 3, 14, 10, 0, 6, 13}
    };

    // S-Box 5
    private static final int[][] S5 = {
            {2, 12, 4, 1, 7, 10, 11, 6, 8, 5, 3, 15, 13, 0, 14, 9},
            {14, 11, 2, 12, 4, 7, 13, 1, 5, 0, 15, 10, 3, 9, 8, 6},
            {4, 2, 1, 11, 10, 13, 7, 8, 15, 9, 12, 5, 6, 3, 0, 14},
            {11, 8, 12, 7, 1, 14, 2, 13, 6, 15, 0, 9, 10, 4, 5, 3}
    };

    // S-Box 8
    private static final int[][] S8 = {
            {13, 2, 8, 4, 6, 15, 11, 1, 10, 9, 3, 14, 5, 0, 12, 7},
            {1, 15, 13, 8, 10, 3, 7, 4, 12, 5, 6, 11, 0, 14, 9, 2},
            {7, 11, 4, 1, 9, 12, 14, 2, 0, 6, 10, 13, 15, 3, 5, 8},
            {2, 1, 14, 7, 4, 10, 8, 13, 15, 12, 9, 0, 3, 5, 6, 11}
    };

    /**
     * Method to perform substitution using an S-Box.
     * @param sBox The S-Box table.
     * @param input A 6-bit binary input as a string.
     * @return A 4-bit output as a string.
     */
    private static String sBoxSubstitution(int[][] sBox, String input) {
        // Parse row and column from the 6-bit input
        int row = Integer.parseInt("" + input.charAt(0) + input.charAt(5), 2); // Row: First and last bits
        int col = Integer.parseInt(input.substring(1, 5), 2);                 // Column: Middle 4 bits

        // Perform substitution
        int output = sBox[row][col];

        // Convert the 4-bit integer output to binary and format to 4 bits
        return String.format("%4s", Integer.toBinaryString(output)).replace(' ', '0');
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for a 6-bit binary input
        System.out.println("Enter a 6-bit binary number (only 0s and 1s):");
        String input = scanner.nextLine();

        // Validate the input length and content
        while (input.length() != 6 || !input.matches("[01]+")) {
            System.out.println("Invalid input! Please enter exactly 6 bits (only 0s and 1s):");
            input = scanner.nextLine();
        }

        // Prompt the user to select an S-Box
        System.out.println("Select an S-Box (1, 5, or 8):");
        int sBoxChoice = scanner.nextInt();

        // Perform substitution based on S-Box selection
        String output;
        switch (sBoxChoice) {
            case 1:
                output = sBoxSubstitution(S1, input);
                System.out.println("Output (4 bits) after S-Box 1 substitution: " + output);
                break;
            case 5:
                output = sBoxSubstitution(S5, input);
                System.out.println("Output (4 bits) after S-Box 5 substitution: " + output);
                break;
            case 8:
                output = sBoxSubstitution(S8, input);
                System.out.println("Output (4 bits) after S-Box 8 substitution: " + output);
                break;
            default:
                System.out.println("Invalid S-Box choice! Please choose 1, 5, or 8.");
        }

        scanner.close();
    }
}
