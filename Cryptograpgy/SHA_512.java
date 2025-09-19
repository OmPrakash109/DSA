package Cryptograpgy;

import java.util.Scanner;

public class SHA_512 {
    public static void doPadding(long mLen)
    {
        long temp = (mLen + 1) % 1024;
        long k = (896 - temp + 1024) % 1024;
        long totalLength = mLen + 1 + k + 128;
        long noOfBlocks = totalLength / 1024;

        System.out.println("For message length = " + mLen + " bits:");
        System.out.println("Padding bits: " + (k+1) + " bits (1 followed by " + k + " zeros)");
        System.out.println("Total number of blocks: " + noOfBlocks);
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the message length in bits:");
        long messageLength = sc.nextLong();

        doPadding(messageLength);
        sc.close();
    }
}