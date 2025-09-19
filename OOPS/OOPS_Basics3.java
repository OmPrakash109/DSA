package OOPS;

//Polymorphism ~ many forms
//TYPE 1 - Function Overloading - same function name but either number of params are different or type of params are different or both
public class OOPS_Basics3 {

    public static int sum(int a, int b)
    {
        return a + b;
    }

    public static int sum(int a, int b, int c)
    {
        return a + b + c;
    }

    public static double sum(double a, double b)
    {
        return a + b;
    }

    public static void main(String[] args) {

        System.out.println(sum(1,2));
        System.out.println(sum(1,2,3));
        System.out.println(sum(1.4, 2.6));

    }
}
