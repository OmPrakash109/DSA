package Recursion.yt;

import java.util.Scanner;

public class ReverseAString
{
    static String newStr = "";
    public static void revString(String str, int index)  //Pragya  --> i = 0, j = 5
    {
//
//        //converting the given string into stringbuilder
//        StringBuilder sb = new StringBuilder(str);
//
//        //base case
//        if(i >= j)
//        {
//            System.out.println(str);
//
//            return;
//        }
//
//        //swapping the ith and jth character of the stringbuilder
//        char temp = sb.charAt(i);
//        sb.setCharAt(i, sb.charAt(j));
//        sb.setCharAt(j, temp);
//        str = sb.toString();
//
//
//
//        //recursive case
//        revString(str, ++i, --j);



        //base case
        if(index < 0)
        {
            System.out.println(newStr);
            return;
        }

        //recursive case
        newStr += str.charAt(index);  //ABCD -->
        revString(str, --index);


    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();
         revString(str, str.length() - 1);


    }
}

