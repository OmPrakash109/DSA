package OOPS;

class Car
{
    int type;
    int mirror;

    Car()
    {
        type = 4;
        mirror = 4;
        System.out.println("Car Constructor called");
    }

}

class BMW extends Car
{
    String engine;

    BMW()
    {
        //By default parent class constructor is called
        engine = "BMW Special Engine";
        System.out.println("BMW Consructor called");
    }
}

public class InheritanceEx1 {
    public static void main(String[] args) {
//        Car obj = new Car();
        BMW obj2 = new BMW();       //on making the constructor of child class, the constructor of it's parent class is automatically called

        System.out.println(obj2.type);
    }
}
