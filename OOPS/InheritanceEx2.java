package OOPS;

class Car2
{
    int type;
    int mirror;

    Car2()
    {
        type = 4;
        mirror = 4;
        System.out.println("Car Constructor called");
    }

    Car2(int m)
    {
        System.out.println("Car Parameterized Constructor Called");
        mirror = m;
    }

}

class BMW2 extends Car2
{
    String engine;

    BMW2()
    {
        //If we are writing super keyword in child class, it must be first line of the child class constructor
//        super();    //is we just write super() then it'll call default constructor of parent class
        super(2);       //super keyword to call the parameterized constructor of parent class
        engine = "BMW Special Engine";
        System.out.println("BMW Consructor called");
    }
}

public class InheritanceEx2 {
    public static void main(String[] args) {
//        Carr obj = new Carr();
        BMW2 obj2 = new BMW2();       //on making the constructor of child class, the constructor of it's parent class is automatically called

    }
}
