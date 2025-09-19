package PrepInsta.Day_2.Java_Basics_2;

import java.util.Scanner;

public class UserInput
{
    public static void main(String[] args) //String[] args - means our command line can accept String array arguments as input
    {
        //Scanner Class allow us to take user input
        Scanner sc = new Scanner(System.in);  //System.in - is the argument which allow us to take the input with the help of Scanner class so our System will access the input stream to take the input
        int a = sc.nextInt();
        double b = sc.nextDouble();
        boolean c = sc.nextBoolean();
        char d = sc.next().charAt(0);
        String word = sc.next();    //to input single word
        sc.nextLine();  //MUST write after sc.next() to fill the rest of the line after the input word so that next input value gets input in next line;
        String line = sc.nextLine();
        long e = sc.nextLong();
        float f = sc.nextFloat();
        System.out.println("Value of a: " + a);
        System.out.println("Value of b: " + b);
        System.out.println("Value of c: " + c);
        System.out.println("Value of d: " + d);
        System.out.println("Value of word: " + word);
        System.out.println("Value of line: " + line);
        System.out.println("Value of e: " + e);
        System.out.println("Value of f: " + f);
    }
}
