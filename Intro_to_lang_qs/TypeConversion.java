package Intro_to_lang_qs;

public class TypeConversion {
    public static void main(String[] args) {

        int a = 5;
        // Java treats integer number as int
      // 5 is treated as int and then converted to long using implicit type casting
        long b = 5;

        // 1000000000000 cannot be treated as int as it is too large number
        // In this scenario we can use L/l
        long c = 1000000000000l;

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

        //Java will treat decimal number as double
        double z = 3.0;

        //3.5 is treated as double
        // double to float (Explicit type casting)
        // 3.5F or 3.5f will be treated as float
        float y = 3.5f;

        System.out.println(z);
        System.out.println(y);

        //smaller to bigger datatype
        //implicit type casting
        int a1 = 5;
        long b1 = a1;

        System.out.println(a1);
        System.out.println(b1);

        //bigger datatype to smaller (there can be data loss/lossy conversion)
        //explicit type casting
        //there can be data loss
        //forceful conversion

        long c1 = 10;
        int d1 = (int)c1;

        System.out.println(c1);
        System.out.println(d1);

        //smaller datatype to bigger datatype
        //implicit type conversion
        float a2 = 3.5f;
        double b2 = a2;

        System.out.println(a2);
        System.out.println(b2);

        //bigger datatype to smaller datatype
        //explicit
        double c3 = 3.8;
        float d3 = (float)c3;
        System.out.println(c3);
        System.out.println(d3);

        long a4 = 1000000000000l;
        int b4 = (int)a4;  //1000000000000 is out of integer range so there will be overflow and b4 will store garbage value(useless value)
        System.out.println(a4);
        System.out.println(b4);



    }
}
