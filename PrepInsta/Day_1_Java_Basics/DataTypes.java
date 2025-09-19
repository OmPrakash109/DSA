package PrepInsta.Day_1_Java_Basics;

public class DataTypes
{
    public static void main(String[] args)
    {
        //Integer
        byte a = 5;
        short b = 10000;
        int c = 100000;
        long d = 5L;
        System.out.println("Value of a: " + a);
        System.out.println("Value of b: " + b);
        System.out.println("Value of c: " + c);
        System.out.println("Value of d: " + d);

        //Decimal
        float e = 5.3123456789f;    //will short only till 7 decimal points rounded at last
        double f = 6.2424;
        System.out.println("Value of e: " + e);
        System.out.println("Value of f: " + f);

        //Character
        char g = 'a';
        System.out.println("Value of g: " + g);

        //Boolean
        boolean h = false;
        System.out.println("Value of h: " + h);

        //Non-Primitive data types
        String name = "Om Prakash Bhagat";
        System.out.println("Value of name: " + name);

    }
}
