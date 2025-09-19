package PrepInsta.Day_2.OOPS;

abstract class Parent   //can't create obj of the abstract class so instantiated using its child class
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
    public Parent()
    {
        System.out.println("Constructor of 'abstract' parent class which is being invoked on it's child class obj creation.");
    }
}

class Child1 extends Parent
{
    public void intro() //Interited class of an 'abstract' class must define the abstract method declared in abstract class.
    {
        System.out.println("Hey i am child of parent.");
    }
}

public class AbstractEx
{
    public static void main(String[] args) {
        Child1 obj = new Child1();
        obj.intro();
        obj.money();

    }
}
