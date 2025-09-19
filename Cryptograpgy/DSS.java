package Cryptograpgy;


import java.math.BigInteger;
import java.util.Scanner;

public class DSS
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter prime number p: ");

        BigInteger p = scanner.nextBigInteger();
        System.out.print("Enter prime number q (should be a factor of p-1): ");
        BigInteger q = scanner.nextBigInteger();

        System.out.print("Enter private key x: ");
        BigInteger x = scanner.nextBigInteger();
        System.out.print("Enter random integer k: ");
        BigInteger k = scanner.nextBigInteger();
        System.out.print("Enter hash of the message (h): ");
        BigInteger h = scanner.nextBigInteger();

        BigInteger g = BigInteger.valueOf(2).modPow(p.subtract(BigInteger.ONE).divide(q), p);

        BigInteger y = g.modPow(x, p);

        BigInteger r = g.modPow(k, p).mod(q);
        BigInteger kInv = k.modInverse(q);
        BigInteger s = kInv.multiply(h.add(x.multiply(r))).mod(q);

        System.out.println("\nSender Side:");
        System.out.println("g: " + g);
        System.out.println("Public key (y): " + y);
        System.out.println("Signature (r, s): (" + r + ", " + s + ")");

        BigInteger w = s.modInverse(q);
        BigInteger u1 = h.multiply(w).mod(q);
        BigInteger u2 = r.multiply(w).mod(q);
        BigInteger v = g.modPow(u1, p).multiply(y.modPow(u2, p)).mod(p).mod(q);

        System.out.println("\nReceiver Side:");
        System.out.println("w: " + w);
        System.out.println("u1: " + u1);
        System.out.println("u2: " + u2);
        System.out.println("Verification result: " + v);


        if (v.equals(r)) {
            System.out.println("Signature is VALID.");
        } else {
            System.out.println("Signature is INVALID.");
        }

        scanner.close();
    }
}