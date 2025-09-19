package Strings_prev.Intermediate;

//It can be done using .split() method also for storing the space-separated words into an array
//but doing like this will improve implementation skills and in Interview also, we barely use in-built functions

import java.util.Scanner;

public class ReversedOrderOfWords
{
    public static String reverseTheArray(String[] strArr)
    {
        int len = strArr.length;

        //Now that we have store the individual words in array, we made this function to reverse the string array
        int i = 0;
        int j = len - 1;
        while(i < j)
        {
            String temp = strArr[i];
            strArr[i] = strArr[j];
            strArr[j] = temp;
            i++;
            j--;
        }

        StringBuilder sb = new StringBuilder();
        for(int k = 0; k < len; k++)
        {
            sb.append(strArr[k]);
            if(k != len - 1)
            {
                sb.append(" ");
            }
        }
        return sb.toString();
    }
    public static String reverseOrder(String str)
    {
        int len = str.length();

        //In order to store the individual words of the sentence in an array, we first have to find out the size of the array to be made(if we're not using ArrayList)
        //For that, we count the number of spaces in the given sentence, and the number of words in the sentence will be 1 more than the number of spaces, so size of array will be numberOfSpaces + 1

        int countSpaces = 0;
        for(int i = 0; i < len; i++)
        {
            if(str.charAt(i) == ' ')
            {
                countSpaces++;
            }
        }
        int countWords = countSpaces + 1;
        String[] strArr = new String[countWords];

        String currentWord = "";
        int index = 0;
        for(int i = 0; i < len; i++)
        {
            if(str.charAt(i) != ' ')
            {
                currentWord += str.charAt(i);
            }
            else
            {
                strArr[index] = currentWord;
                currentWord = "";
                index++;
            }
        }
        strArr[index] = currentWord;

        String result = reverseTheArray(strArr);

        return result;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        String reversedWords = reverseOrder(str);
        System.out.println(reversedWords);
    }
}
