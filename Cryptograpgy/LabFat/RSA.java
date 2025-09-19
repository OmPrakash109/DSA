package Cryptograpgy.LabFat;

import java.util.Scanner;
import java.math.BigInteger;

public class RSA
{
    public static int gcd(int a, int b)
    {
        if(a==0)
        {
            return b;
        }
        return gcd(b%a, a);
    }

    public static int findPrivateKey(int e, int phiN)
    {
        int i;
        for(i = 1; i < phiN; i++)
        {
            if((i*e) % phiN == 1)
            {
                break;
            }
        }
        return i;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();
        int q = sc.nextInt();

        int n = p*q;
        int phiN = (p-1)*(q-1);

        System.out.printf("Enter public key (which is coprime to phiN = %d", phiN);
        int e = sc.nextInt();

        if(gcd(e, phiN) !=1)
        {
            System.out.println("Invalid public key");
        }

        int d = findPrivateKey(e, phiN);


        //Encryption
        System.out.println("Enter message: ");
        BigInteger PT = sc.nextBigInteger();
        BigInteger N = new BigInteger(String.valueOf(n));
        BigInteger CT = PT.pow(e).mod(N);
        System.out.println("Encrypted Message: " + CT);

        //Decryption
        BigInteger PTT = CT.pow(d).mod(N);
        System.out.println("Decrypted Message: " + PT);
    }
}
