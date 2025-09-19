package Cryptograpgy;

import java.math.BigInteger;

public class RSA_modulus {
    public static void main(String[] args) {
        BigInteger C = BigInteger.valueOf(44);
        BigInteger d = BigInteger.valueOf(107);
        BigInteger n = BigInteger.valueOf(187);

        // Perform modular exponentiation: C^d mod n
        BigInteger M = C.modPow(d, n);

        System.out.println("Decrypted Message (M): " + M);
    }
}
