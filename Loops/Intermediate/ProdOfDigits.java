package Loops.Intermediate;

import java.util.Scanner;

public class ProdOfDigits {

    public static int prodOfDig(int num) {
        if (num == 0) return 0;
        int prod = 1;
        while(num > 0){
            prod *= num % 10;
            num /= 10;
        }
        return prod;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int result = prodOfDig(num);
        System.out.println(result);
    }
}
