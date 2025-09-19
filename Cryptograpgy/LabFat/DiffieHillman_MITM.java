package Cryptograpgy.LabFat;

import java.math.BigInteger;
import java.sql.SQLOutput;
import java.util.Scanner;

public class DiffieHillman_MITM
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter prime number p: ");
        BigInteger p = sc.nextBigInteger();
        System.out.println("Enter generator g: ");
        BigInteger g = sc.nextBigInteger();

        System.out.println("Enter Alice's private key: ");
        BigInteger a = sc.nextBigInteger();
        System.out.println("Enter Bob's private key: ");
        BigInteger b= sc.nextBigInteger();

        BigInteger A = g.modPow(a,p);
        BigInteger B = g.modPow(b,p);

        System.out.println("Alice's public key: " + A);
        System.out.println("Bob's public key: " + B);

        BigInteger S1 = B.modPow(a,p);
        BigInteger S2 = A.modPow(b,p);

        System.out.println("Alice's shared secret key: " + S1);
        System.out.println("Bob's shared secret key: " + S2);

        System.out.println("\n\n------------MITM----------------");
        System.out.println("Enter Darth's private key: ");
        BigInteger d = sc.nextBigInteger();
        BigInteger D = g.modPow(d,p);
        System.out.println("Darth's pubic key: " + D);
        BigInteger darthSecretAlice = A.modPow(d,p);
        BigInteger darthSecretBob = B.modPow(d,p);
        System.out.println("Darth secret key with Alice (pretending to be BoB: " + darthSecretAlice);
        System.out.println("Darth secret key with Bob (pretending to be Alice: " + darthSecretBob);
    }
}
