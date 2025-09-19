package Strings_prev.UsingStringClass;

import java.util.Scanner;

public class ReverseStringUsingTwoPointer {

    public static String reverseTheString(String str){
        // Convert string to character array for mutability (can also use StringBuilder)
        char[] charArr = str.toCharArray();     //since strings are immutable so converted into character array to reverse the string by swapping with the help of temp variable(using two pointer), we don't even need to do these if we use StringBuilder
        int i = 0;
        int j = charArr.length - 1;

        while(i < j){
            char temp = charArr[i];
            charArr[i] = charArr[j];
            charArr[j] = temp;
            i++;
            j--;
        }
        // Convert character array back to string
        return new String(charArr);    //To convert a char[] back into a String, we should use the constructor 'new String(charArr)'
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String reversedStr = reverseTheString(str);
        System.out.println(reversedStr);
    }
}
