package OA;

/*
Encryption rule:
- in place of vowel, put immediate next consonant
- in place of consonant, put immediate next vowel  (immediate vowel to v,w,x,y,z  is 'a')
- if current char is not a letter, then place char as it is.
*/

import java.util.Scanner;

public class ImmediateVowelConsonent
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String encryptedString = encryptString(str);
        System.out.println(encryptedString);
    }

    public static String encryptString(String str)
    {
        StringBuilder sb = new StringBuilder();     //we are using StringBuilder to store the encrypted string as we will be making encrypted String letter by letter so we can append in StringBuilder

        //iterating through each char to check whether it is vowel or consonent
        for(char c : str.toCharArray())
        {
            //first check whether it is current char is letter or not, if is it character then only we will do modification or else we place as it is
            if(Character.isLetter(c))
            {
                //if the curr char is uppercase, if yes then store the property in a boolean variable and convert it to lower case, and while appending its modified char, we will append according to its case (by checking this boolean variable)
                boolean isUpperCase = Character.isUpperCase(c);
                char lowerC = Character.toLowerCase(c);
                char replacement;   //we don't directly append in sb, but store in char variable as before appending we have to check if it was an UpperCase letter, so we do append after checking for vowel and consonant conditions.

                //if current char is vowel, put its immediate next char as it will obviously be a immediate next consonant.
                if(lowerC == 'a' || lowerC == 'e' || lowerC == 'i' || lowerC == 'o' || lowerC == 'u')
                {
                    replacement = (char)(lowerC + 1);
                }
                //else if current char is consonant, check which vowel is just ahead current char, in the order of e, i, o, u, a
                else if(lowerC < 'e')    //if current char is less than 'e', it means the immediate next vowel to current char will be 'e'
                {
                    replacement = 'e';
                }
                else if(lowerC < 'i')
                {
                    replacement = 'i';
                }
                else if(lowerC < 'o')
                {
                    replacement = 'o';
                }
                else if(lowerC < 'u')
                {
                    replacement = 'u';
                }
                else    //if it is not < e, < i, < o, < u, then it is definitely either if v,w,x,y,z and a is immediate next vowel to them.
                {
                    replacement = 'a';
                }

                //before appending in sb, check whether curr char was uppercase or not, and append the replacement char accordingly (that's why we declared 'replacement' var)
                if(isUpperCase)
                {
                    sb.append(Character.toUpperCase(replacement));
                }
                else
                {
                    sb.append(replacement);
                }
            }
            else        //if the curr char is not a letter, then append it as it is
            {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
