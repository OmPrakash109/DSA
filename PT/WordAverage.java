package PT;

//Word average of a word is found by finding the average of ASCII value of letters of the string

public class WordAverage
{
    public static void main(String[] args) {

    }

    public static double wordAverage(String word)
    {
        int sum = 0;
        for(int i = 0; i < word.length(); i++)
        {
            sum += (int)word.charAt(i);
        }
        return sum/word.length();
    }
}
