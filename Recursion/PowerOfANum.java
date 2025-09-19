package Recursion;

public class PowerOfANum {
    public static int Power(int a, int b) {
        if (b == 0) {
            return 1;
        }

        int result = a * Power(a, b - 1);
        return result;
    }

    public static void main(String[] args)
    {
        int a = 2;
        int b = 10;
        System.out.println(Power(a,b));

    }
}
