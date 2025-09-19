package OOPS;

class Carr
{
    String name;
    int maxSpeed;
    int petrol;
    String type;

    Carr() // default constructor - set the initial value of data members of the class
    {       //Non-parameterized constructor
        name = "BMW";
        maxSpeed = 200;
        petrol = 7;
        type = "manual";
    }

    //Parameterized Constructor
    Carr(String n, int m, int p, String t)
    {
        name = n;
        maxSpeed = m;
        petrol = p;
        type = t;
    }

    Carr(String n, String t)
    {
        name = n;
        type = t;
    }

    void move()
    {
        System.out.println("Move the car");
    }

    void stop()
    {
        System.out.println("Stop the car");
    }
}

public class OOPS_Basics2 {
    public static void main(String[] args) {

        Carr obj1 = new Carr();
        //printing values corresponding to object obj1, means what obj1 is pointing at
        System.out.println(obj1.name);
        System.out.println(obj1.maxSpeed);
        System.out.println(obj1.petrol);
        System.out.println(obj1.type);

        Carr obj2 = new Carr("Audi", 180, 5, "manual");
        //printing values corresponding to object obj2
        System.out.println(obj2.name);
        System.out.println(obj2.maxSpeed);
        System.out.println(obj2.petrol);
        System.out.println(obj2.type);

        Carr obj3 = new Carr("Ferrari", "manual");
        //printing values corresponding to object obj3
        System.out.println(obj3.name);
        System.out.println(obj3.maxSpeed);
        System.out.println(obj3.petrol);
        System.out.println(obj3.type);
    }
}
