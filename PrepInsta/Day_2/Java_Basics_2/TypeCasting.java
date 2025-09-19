package PrepInsta.Day_2.Java_Basics_2;

public class TypeCasting
{
    public static void main(String[] args)
    {
        //Implicit type casting/conversion - means done automatically - when converting smaller data type to larger
        byte a = 5;
        int b = a;
        System.out.println(a + " " + b);

        //Explicit type casting/conversion – means done manually – when converting larger data type to smaller.
        long c = 20;
        int d = (int)c;
        System.out.println(c + " " + d);


    }


}
