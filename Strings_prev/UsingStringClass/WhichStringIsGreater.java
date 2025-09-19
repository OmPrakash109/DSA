package Strings_prev.UsingStringClass;

import java.util.Scanner;

public class WhichStringIsGreater {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();

        if(str1.compareTo(str2) > 0){
            System.out.println("First string is bigger");
        } else if(str1.compareTo(str2) < 0){
            System.out.println("Second string is bigger");
        } else{
            System.out.println("Both strings are equal");
        }

    }
}
