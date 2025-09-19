package Cryptograpgy;

import java.util.Scanner;

public class PlayfairCipherDecryption {
    static void decryptPfCt(String ciphertext, String key) {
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

        // Decrypt the ciphertext
        String plaintext = decrypt(ciphertext, matrix);

        // Remove filler character 'X' used in decryption for consecutive identical letters and at the end
        plaintext = removeFiller(plaintext);

        // Final cleanup for trailing 'X'
        plaintext = removeTrailingX(plaintext);

        System.out.println("Decrypted Plaintext: " + plaintext.toUpperCase());
    }

    // Decrypt the ciphertext using Playfair cipher rules
    static String decrypt(String ct, char[][] matrix) {
        StringBuilder plaintext = new StringBuilder();

        for (int i = 0; i < ct.length(); i += 2) {
            char first = ct.charAt(i);
            char second = ct.charAt(i + 1);

            int[] firstPos = findPosition(first, matrix);
            int[] secondPos = findPosition(second, matrix);

            if (firstPos[0] == secondPos[0]) {
                // Same row
                plaintext.append(matrix[firstPos[0]][(firstPos[1] + 4) % 5]); // Move left
                plaintext.append(matrix[secondPos[0]][(secondPos[1] + 4) % 5]);
            } else if (firstPos[1] == secondPos[1]) {
                // Same column
                plaintext.append(matrix[(firstPos[0] + 4) % 5][firstPos[1]]); // Move up
                plaintext.append(matrix[(secondPos[0] + 4) % 5][secondPos[1]]);
            } else {
                // Rectangle
                plaintext.append(matrix[firstPos[0]][secondPos[1]]);
                plaintext.append(matrix[secondPos[0]][firstPos[1]]);
            }
        }

        return plaintext.toString();
    }

    // Find the position of a character in the cipher matrix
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

    // Remove filler character 'X' used in decryption for consecutive identical letters
    static String removeFiller(String plaintext) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < plaintext.length(); i++) {
            if (plaintext.charAt(i) == 'X' && i + 1 < plaintext.length() && plaintext.charAt(i + 1) != 'X' && i > 0 && plaintext.charAt(i - 1) == plaintext.charAt(i + 1)) {
                continue; // Skip 'X' if it's between two identical letters (from encryption filler)
            }
            result.append(plaintext.charAt(i));
        }
        return result.toString();
    }

    // Final cleanup for trailing 'X'
    static String removeTrailingX(String plaintext) {
        if (plaintext.endsWith("X")) {
            plaintext = plaintext.substring(0, plaintext.length() - 1);
        }
        return plaintext;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter ciphertext: ");
        String ciphertext = sc.nextLine().toUpperCase().replaceAll("[^A-Z]", "");

        System.out.println("Enter key: ");
        String key = sc.nextLine();

        decryptPfCt(ciphertext, key);
    }
}
