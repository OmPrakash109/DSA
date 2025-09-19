package Cryptograpgy;

import java.util.Scanner;

public class DESPermutations {

    // Initial Permutation (IP) Table
    private static final int[] IP = {
            58, 50, 42, 34, 26, 18, 10, 2,
            60, 52, 44, 36, 28, 20, 12, 4,
            62, 54, 46, 38, 30, 22, 14, 6,
            64, 56, 48, 40, 32, 24, 16, 8,
            57, 49, 41, 33, 25, 17,  9, 1,
            59, 51, 43, 35, 27, 19, 11, 3,
            61, 53, 45, 37, 29, 21, 13, 5,
            63, 55, 47, 39, 31, 23, 15, 7
    };

    // Final Permutation (FP) Table
    private static final int[] FP = {
            40, 8, 48, 16, 56, 24, 64, 32,
            39, 7, 47, 15, 55, 23, 63, 31,
            38, 6, 46, 14, 54, 22, 62, 30,
            37, 5, 45, 13, 53, 21, 61, 29,
            36, 4, 44, 12, 52, 20, 60, 28,
            35, 3, 43, 11, 51, 19, 59, 27,
            34, 2, 42, 10, 50, 18, 58, 26,
            33, 1, 41,  9, 49, 17, 57, 25
    };

    // Method to perform permutation using a given table
    private static int[] permute(int[] input, int[] table) {
        int[] output = new int[table.length];
        for (int i = 0; i < table.length; i++) {
            output[i] = input[table[i] - 1]; // Table values are 1-based
        }
        return output;
    }

    // Method to print a 64-bit binary array
    private static void printBits(int[] bits) {
        for (int i = 0; i < bits.length; i++) {
            System.out.print(bits[i]);
            if ((i + 1) % 8 == 0) System.out.print(" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user for a 64-bit binary input
        System.out.println("Enter a 64-bit binary number (only 0s and 1s):");
        String binaryInput = scanner.nextLine();

        // Validate the input length and characters
        while (binaryInput.length() != 64 || !binaryInput.matches("[01]+")) {
            System.out.println("Invalid input! Please enter exactly 64 bits (only 0s and 1s):");
            binaryInput = scanner.nextLine();
        }

        // Convert input string to a binary array
        int[] plaintext = new int[64];
        for (int i = 0; i < 64; i++) {
            plaintext[i] = Character.getNumericValue(binaryInput.charAt(i));
        }

        System.out.println("\nOriginal Plaintext:");
        printBits(plaintext);

        // Perform Initial Permutation
        int[] initialPermutation = permute(plaintext, IP);
        System.out.println("\nAfter Initial Permutation:");
        printBits(initialPermutation);

        // Perform Final Permutation
        int[] finalPermutation = permute(initialPermutation, FP);
        System.out.println("\nAfter Final Permutation:");
        printBits(finalPermutation);

        scanner.close();
    }
}

