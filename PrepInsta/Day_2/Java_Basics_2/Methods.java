package PrepInsta.Day_2.Java_Basics_2;

public class Methods
{
    public static void main(String[] args)
    {
        add(5,6);
        int product = mul(3,5);
        System.out.println(product);
    }

    public static void add(int a, int b)
    {
        System.out.println(a+b);
    }

    public static int mul(int a, int b)
    {
        return a * b;
    }
}
