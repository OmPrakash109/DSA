package OOPS;


import java.sql.SQLOutput;

//Multilevel inheritance
//C -- > B --> C
class A
{
    A()
    {
        System.out.println("Constructor 1");
    }

    A(String name)
    {
        A obj = new A();            // as can't use two super keyword inside B's constructor so made obj of Class A and called constructor to call default constructor, can use this() keyword alsoss
        System.out.println("Parameterized Constructor " + name);

    }
}

class B extends A
{
    B()
    {
        super("om");
        System.out.println("Constructor 2");
    }
}

class C extends B
{
    C()
    {
        System.out.println("Constructor 2");
    }
}

//If we have same function in child class and parent class
//then Child class function is preferred
//Overriding
public class InheritanceEx3 {
    public static void main(String[] args) {
        C obj = new C();
    }
}
