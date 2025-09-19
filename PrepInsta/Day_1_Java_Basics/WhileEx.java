package PrepInsta.Day_1_Java_Basics;

public class WhileEx
{
    public static void main(String[] args)
    {
        //while loop - used when you do not know how many times code will execute but we know stopping condition, so we write opposite of stopping condition as executing condition

        //write a program which tell how many times a number is divisible by 5

        int count = 0;
        int num = 25;
        while(num % 5 == 0)
        {
            count++;
            num /= 5;
        }

        System.out.println(count);
    }
}
