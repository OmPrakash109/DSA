package PrepInsta.Day_2.OOPS;

class Parents   // parent/super class
{
    String name = "parent";
    String car = "Honda city";
    int money = 10000;
}

class Child extends Parents // child/sub class
{
    void intro()
    {
        System.out.println("Hey i am child class of my " + name + " class");
    }
}

public class Inheritance
{
    public static void main(String[] args)
    {
        Child obj = new Child();
        obj.intro();
        System.out.println(obj.car);
    }
}


