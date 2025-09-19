package PrepInsta.Day_2.OOPS;

//Run Time polymorphism - Method overriding - called run time as only on run-time, the different methods are identified as they have same name, type and number of parameters so not identified on compile-time
//methods with same name and also same type and same number of parameters
//but among parent class and inherited class
class First
{
    void intro()
    {
        System.out.println("Hey I am first class");
    }
    String money = "1Cr";
}

class Second extends First
{
    String money = "10Lakhs";
    void intro()
    {
        System.out.println("Hey I am second class");
        super.intro();   //'super' keyword is used to give the priority to the parent class
        System.out.println(money);
        System.out.println(super.money);
    }
}

public class Polymorphism
{

    //Compiler Time polymorphism - Method overloading - called compile time polymorphism as at compile time, the compiler identifies the data types and number of parameters
    //methods with same name with either different number of parameters or different types of parameters or both
    //but within same class
    static void add(int a, int b)
    {
        System.out.println("1st method: ");
        System.out.println(a+b);
    }

    static void add(int a, int b, int c)
    {
        System.out.println("2nd method: ");
        System.out.println(a+b+c);
    }

    static void add(float a, double b)
    {
        System.out.println("3rd method: ");
        System.out.println(a+b);
    }


    public static void main(String[] args)
    {
        //Compile time polymorphism/Method overloading calls
        add(1,2);
        add(1,2,3);
        add(1.2f, 2.2);

        //Run time polymorphism/Method overriding calls
        Second obj = new Second();
        obj.intro();


        //experiments
        First obj2 = new First();   //if want to access the intro() method of parent class then write parent on right side while object creation or allocate memory using 'new' keyword through parent class
        obj2.intro();
        First obj3 = new Second();  //whatever class we use either parent or derived for allocating memory using 'new' keyword, the created object if of that.
        obj3.intro();

    }
}
