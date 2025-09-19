package OOPS;

abstract class Car3
{
    //implementation hide
    public abstract void engine();      //abstract method can be used only inside abstract class

    //implementation detail visible
    public int getTyre()
    {
        return 4;
    }
}

class BMW3 extends Car3
{
    public void engine()
    {
        System.out.println("BMW Engine");
    }
}

public class AbstractClass {
    public static void main(String[] args) {

        BMW3 obj = new BMW3();
        obj.engine();
        System.out.println(obj.getTyre());

    }
}
