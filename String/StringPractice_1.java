package String;

import java.util.Scanner;

public class StringPractice_1
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        String vowels = getVowels(str);
        System.out.println(vowels);
    }

    //logic - make a string "aeiouAEIOU" and iterate over the input string and try to get index of each character of input string using from "aieouAEIOU"
    // using '.indexOf()' and if the char is there in "aeiouAEIOU", append the char into a StringBuilder and finally return the sb.toString();
    public static String getVowels(String str)
    {
        String vowels = "aeiouAEIOU";
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < str.length(); i++)
        {
            if(vowels.indexOf(str.charAt(i)) != -1)     //the method "str.indexOf(char)" returns the index of 'char' character in the string 'str', if the 'char' is not present in 'str', it returns -1
            {
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
    }
}


//If want to get/check the consonants/not vowels then just write if(vowels.indexOf(str.charAt(i) == -1)