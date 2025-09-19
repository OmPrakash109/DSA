package PrepInsta.Day_2.Java_Basics_2;

public class Operators
{
    public static void main(String[] args)
    {
        //Logical operators works on boolean values - true and false
        boolean a = false;
        boolean b = true;
        System.out.println(a && b); //false
        System.out.println(a || b); //true;

        //bit wise operators - works on actual bits, binary values - 0s and 1s
        int c = 5;
        int d = 3;
        System.out.println(c & d);  //1 as 101 & 011
        System.out.println(c | d);  //7 as 101 | 011
        System.out.println(c ^ d);  //6 as 101 ^ 011
        System.out.println(~c);     //-6 as -ve of c+1

    }
}
