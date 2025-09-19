package PrepInsta.Day_2.OOPS;

abstract class Parent1   //can't create obj of the abstract class so instantiated using its child class
{
    //abstract method - defined with 'abstract' keyword
    abstract void intro();

    //concrete method
    public void money()
    {
        System.out.println("1Cr");
    }

    static void check()
    {
        System.out.println("hey");
    }

    //Constructor - invoked at the time of object creation
    // constructors are the methods which does not return any thing and they will have the same name as class name, also they will be executed the time of object creation
    public Parent1()
    {
        System.out.println("Constructor of 'abstract' Inheritance_2 class which is being invoked on it's child class obj creation.");
    }
}

class Child2 extends Parent1
{
    public void intro() //Interited class of an 'abstract' class must define the abstract method declared in abstract class.
    {
        System.out.println("Hey i am child of Inheritance_2.");
    }
}

//Multiple inheritance
class GrandChild extends Child2{
    public void introduction()
    {
        System.out.println("I am the grand child");
    }
}

public class Inheritance_2
{
    public static void main(String[] args) {
        Child2 obj = new Child2();
        obj.intro();
        obj.money();

        GrandChild obj1 = new GrandChild();
        obj1.introduction();
    }
}
