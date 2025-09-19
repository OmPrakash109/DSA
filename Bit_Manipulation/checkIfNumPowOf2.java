package Bit_Manipulation;

import java.util.Scanner;

public class checkIfNumPowOf2
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        if(num <= 0)    //edge case - if number is 0 or less than 0 then it can't be power of 2
        {
            System.out.println("This number is not a power of 2.");
        }
        else
        {
            int val = num & (num-1);    //this line is main login, using bitwise and operator, doing binary AND on n and n-1 will be zero only if n is power of 2
                                        //e.g. 8 = 8 & 7 = 1000 & 0111 = 0000 = 0

            if(val == 0)
            {
                System.out.println("This number is power of 2.");
            }
            else
            {
                System.out.println("This number is not a power of 2");
            }
        }
    }
}
