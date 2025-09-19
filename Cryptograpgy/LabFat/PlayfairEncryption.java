package Cryptograpgy.LabFat;

import java.util.Scanner;

public class PlayfairEncryption
{
    private char[][] matrix = new char[5][5];

    public PlayfairEncryption(String key)
    {
        //generating key matrix in constructor
        key = key.replaceAll("\\s", "").toUpperCase().replace('J', 'I');
        boolean[] used = new boolean[26];
        used['J'-'A'] = true;

        int pos = 0;
        for(char c : key.toCharArray())
        {
            if(c >= 'A' && c <= 'Z' && !used[c - 'A'])
            {
                matrix[pos/5][pos%5] = c;
                used[c-'A']= true;
                pos++;
            }
        }

        for(char c = 'A'; c <= 'Z'; c++)
        {
            if(!used[c-'A'])
            {
                matrix[pos/5][pos%5] = c;
                pos++;
            }
        }
    }

    //printing the key matrix
    public void showMatrix()
    {
        for(int i = 0; i < 5; i++)
        {
            for(int j = 0; j < 5; j++)
            {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public String encrypt(String pText)
    {
        pText = pText.replaceAll("\\s", "").toUpperCase().replace('J', 'I');

        //prepare text by handling duplicates and odd length
        StringBuilder prepared = new StringBuilder();
        //handling dupliates
        for(int i = 0; i < pText.length(); i++)
        {
            prepared.append(pText.charAt(i));
            if(i+1 < pText.length() && pText.charAt(i) == pText.charAt(i+1))
            {
                prepared.append('X');
            }
        }
        //handling odd length
        if(prepared.length() % 2 != 0) prepared.append('X');

        //Encrypting pairs/diagrams
        StringBuilder result = new StringBuilder();
        for(int i = 0; i < prepared.length(); i+=2)
        {
            int[] p1 = getPos(prepared.charAt(i));
            int[] p2 = getPos(prepared.charAt(i+1));

            //same row
            if(p1[0] == p2[0])
            {
                result.append(matrix[p1[0]][(p1[1] + 1) % 5]);
                result.append(matrix[p2[0]][(p2[1] + 1) % 5]);
            }
            //same column
            else if(p1[1] == p2[1])
            {
                result.append(matrix[(p1[0] + 1) % 5][p1[1]]);
                result.append(matrix[(p2[0] + 1) % 5][p2[1]]);
            }
            //rectangle
            else
            {
                result.append(matrix[p1[0]][p2[1]]);
                result.append(matrix[p2[0]][p1[1]]);
            }
        }
        return result.toString();
    }

    public int[] getPos(char c)
    {
        c = (c == 'J') ? 'I' : c;
        for(int i = 0; i < 5; i++)
        {
            for(int j = 0; j < 5; j++)
            {
                if(matrix[i][j] == c) return new int[] {i,j};
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter key");
        PlayfairEncryption cipher = new PlayfairEncryption(sc.nextLine());
        cipher.showMatrix();

        System.out.println("Enter plain text: ");
        String text = sc.nextLine();
        System.out.println("Encrypted: " + cipher.encrypt(text));
    }
}
