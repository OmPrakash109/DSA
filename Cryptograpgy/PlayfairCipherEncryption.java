package Cryptograpgy;

import java.util.Scanner;

public class PlayfairCipherEncryption {
    static void encryptPfPt(String pt, String key) {
        int lenOfKey = key.length();
        char[][] matrix = new char[5][5];

        char[] alpha = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
        int alpha_len = alpha.length;
        key = key.toUpperCase();

        int ctr = -1;

        // Replace 'J' with 'I' if it's present in key
        StringBuilder newKey = new StringBuilder();
        for (int i = 0; i < lenOfKey; i++) {
            if (key.charAt(i) == 'J') {
                newKey.append('I');
            } else {
                newKey.append(key.charAt(i));
            }
        }

        // Fill the matrix with the key
        for (int i = 0; i < lenOfKey; i++) {
            for (int j = 0; j < alpha_len; j++) {
                if (newKey.charAt(i) == alpha[j]) {
                    ctr++;
                    int row = ctr / 5; // division(/), so row doesn't change until it fills
                    int col = ctr % 5; // mod(%), so column changes for each iteration
                    matrix[row][col] = alpha[j];
                    alpha[j] = '0';
                }
            }
        }

        // Fill the remaining matrix with the remaining alphabets
        for (int i = 0; i < alpha_len; i++) {
            if (alpha[i] != '0') {
                ctr++;
                int row = ctr / 5;
                int col = ctr % 5;
                matrix[row][col] = alpha[i];
            }
        }

        // Print the cipher key matrix
        System.out.println("The cipher key matrix is: ");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // Prepare the plaintext
        String preparedPt = preparePlaintext(pt);
        System.out.println("Prepared Plaintext: " + preparedPt.toUpperCase());

        // Encrypt the prepared plaintext
        String ciphertext = encrypt(preparedPt, matrix);
        System.out.println("Ciphertext: " + ciphertext.toUpperCase());
    }

    // Prepare plaintext by handling repeated letters and odd-length cases
    static String preparePlaintext(String pt) {
        StringBuilder preparedPt = new StringBuilder();
        pt = pt.toUpperCase().replaceAll("J", "I").replaceAll("[^A-Z]", ""); // Normalize input

        for (int i = 0; i < pt.length(); i += 2) {
            char first = pt.charAt(i);
            char second = (i + 1 < pt.length()) ? pt.charAt(i + 1) : 'X';

            if (first == second) {
                preparedPt.append(first).append('X');
                i--; // Retry with the second character
            } else {
                preparedPt.append(first).append(second);
            }
        }

        // Add filler character if the length is odd
        if (preparedPt.length() % 2 != 0) {
            preparedPt.append('X');
        }

        return preparedPt.toString();
    }

    // Encrypt the plaintext using Playfair cipher rules
    static String encrypt(String pt, char[][] matrix) {
        StringBuilder ciphertext = new StringBuilder();

        for (int i = 0; i < pt.length(); i += 2) {
            char first = pt.charAt(i);
            char second = pt.charAt(i + 1);

            int[] firstPos = findPosition(first, matrix);
            int[] secondPos = findPosition(second, matrix);

            if (firstPos[0] == secondPos[0]) {
                // Same row
                ciphertext.append(matrix[firstPos[0]][(firstPos[1] + 1) % 5]);
                ciphertext.append(matrix[secondPos[0]][(secondPos[1] + 1) % 5]);
            } else if (firstPos[1] == secondPos[1]) {
                // Same column
                ciphertext.append(matrix[(firstPos[0] + 1) % 5][firstPos[1]]);
                ciphertext.append(matrix[(secondPos[0] + 1) % 5][secondPos[1]]);
            } else {
                // Rectangle
                ciphertext.append(matrix[firstPos[0]][secondPos[1]]);
                ciphertext.append(matrix[secondPos[0]][firstPos[1]]);
            }
        }

        return ciphertext.toString();
    }

    // Finding the position of a character in the cipher matrix
    static int[] findPosition(char c, char[][] matrix) {
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                if (matrix[row][col] == c) {
                    return new int[]{row, col};
                }
            }
        }
        return null; // Character not found (shouldn't happen)
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter plain text: ");
        String pt = sc.nextLine();

        System.out.println("Enter key: ");
        String key = sc.nextLine();

        encryptPfPt(pt, key);
    }
}
