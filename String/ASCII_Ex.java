package String;

public class ASCII_Ex
{
    public static void main(String[] args) {
        //Convering
        String str = "";
        for(char c = 'a'; c <= 'z'; c++)
        {
            str += c;
        }
        System.out.println(str);

        //converting a char into its ASCII
        for(int i = 0; i < str.length(); i++)
        {
            System.out.println(str.charAt(i) + ": " +  (int)str.charAt(i));
        }
    }


}
