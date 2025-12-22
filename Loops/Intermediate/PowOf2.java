package Loops.Intermediate;

import java.util.Scanner;

public class PowOf2 {

    public static boolean isPowOf2(int num) {
        if (num <= 0) return false;
        if (num ==1) return true;
        while(num > 1){
            if(num % 2 == 0) {
                num /= 2;
            }else {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(isPowOf2(num) ? "It is power of 2" : "Not power of 2");

    }

}
