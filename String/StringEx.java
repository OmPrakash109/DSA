package String;

import java.util.Arrays;

public class StringEx
{
    public static void main(String[] args)
    {
        String str1 = "Hello";
        String str2 = "Hello";
        String str3 = new String("Hello");

        // '==' compares reference (memory address)
        System.out.println(str1 == str2);   //output - true - as both of them are stored in same string pool of heap memory and == checks the reference so they will have same reference
        System.out.println(str1 == str3);   //output - false - as String variable be in stored in String pool in heap memory (as both are exact same Strings) with some reference and String object will be stored separately in heap memory so they will have different reference

        // .equals() compares value instead of reference
        System.out.println(str1.equals(str2));  //true - as .equals() compares value and anyway they are having same referece as well as in same string pool of heap memory as both are exact same Strings
        System.out.println(str1.equals(str3));  //true - as .equals() compares the value and not reference


        //find length of string : .length() method
        //convert in lowercase
        String str4 = str1.toLowerCase();
        System.out.println(str4);

        String str5 = str1.toUpperCase();
        System.out.println(str5);

        //substring(start_index, end_index) - end_index is excluded
        String str6 = str1.substring(1,4);
        System.out.println(str6);

        System.out.println(str1.charAt(1));

        //iterate over string
        for(int i = 0; i < str1.length(); i++)
        {
            System.out.print(str1.charAt(i) + " ");
        }

        //convert string to array
        //toCharArray()
        char[] arr = str1.toCharArray();
        System.out.println(arr[3]);

        //concatenation means joining two strings
        System.out.println(str1.concat(str4));

        //convert String into String array using .split(splitter) at some splitter
        String str7 = "We are going to split this string at white spaces.";

        String[] strArr = str7.split("");   //split each character including whitespaces
        String[] strArr1 = str7.split(" ");
        String[] strArr2 = str7.split("i");

        System.out.println(Arrays.toString(strArr));
        System.out.println(Arrays.toString(strArr1));
        System.out.println(Arrays.toString(strArr2));

        String str8 = "";
        for(int i = 0; i < strArr2.length; i++)
        {
            str8 += strArr2[i];
        }

        System.out.println(str8);

    }
}



/*
There are 2 types of memory:
1. heap - has String pool inside
2. stack - stores function calls, primitive data types
*/