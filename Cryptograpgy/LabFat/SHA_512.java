package Cryptograpgy.LabFat;

import java.util.Scanner;

public class SHA_512
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter message: ");
        String message = sc.nextLine();
        long originalMessageBits = message.length() * 8L;
        long totalBitsWith1 = originalMessageBits + 1;

        long remainder = totalBitsWith1 % 1024;
        long paddingBits;

        if(remainder <= 896)
        {
            paddingBits = 896 - remainder;
        }
        else {
            paddingBits = (1024 - remainder) + 896;
        }

        long finalTotalBits = totalBitsWith1 + paddingBits + 128;
        long totalBlocks = finalTotalBits/1024;

        System.out.println(originalMessageBits);
        System.out.println(paddingBits+1);
        System.out.println(finalTotalBits);
        System.out.println(totalBlocks);
    }

}
