package PrepInsta.Day_1_Java_Basics;

public class DoWhileEx
{
    public static void main(String[] args)
    {
        //do-while loop - used when we want to run the code at least once
        int a = 5;
        int b = 10;

        do
        {
            System.out.println(a);
            a++;
        }while(a > b);
    }
}
