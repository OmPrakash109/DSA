package Maths;

public class MOD {
    public static void main(String[] args) {
        // sum = 1 + 2 + 3 + 4 ... N
        //find sum modulus 10^9 + 7

        int n = 1000;
        int MOD = 1000000007;
        long sum = 0;

        long product = 1;

        //(a + b)%M = (a%M + b%M) % M;      //RHS wale use karte
        //(a * b)%M = (a%M * b%M) % M;
        //(a - b)%M = (a%M - b%M) % M;
        //(a / b)%M = (a%M & * b^-1%M)%M; (NUMBER THEORY)

        for(int i = 1; i <= n; i++)
        {
            sum = (sum%MOD + i%MOD)%MOD;
            product = (product%MOD * i%MOD)%MOD;
        }

        System.out.println(sum);       //can also write as sum%MOD and product%MOD
        System.out.println(product);
    }
}
