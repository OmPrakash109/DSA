package OOPS;

class Student2
{
    String name;
    int age;

    //Default Constructor
    Student2()
    {
        name = "Deepak";
        age = 20;
    }

    //Parameterized Constructor
    Student2(String n, int a)
    {
        name = n;
        age = a;
    }

    //COPY Constructor : Parameter = object
    Student2(Student2 obj)
    {
        name = obj.name;
        age = obj.age;
    }

}


public class CopyConstructor {
    public static void main(String[] args) {

        Student2 obj =  new Student2(); //default constructor
        System.out.println(obj.name);
        System.out.println(obj.age);


        Student2 obj2 = new Student2("Saksham", 30); //parameterized constructor
        System.out.println(obj2.name);
        System.out.println(obj2.age);

        Student2 obj3 = new Student2(obj2);  //COPY constructor
        System.out.println(obj3.name);
        System.out.println(obj3.age);
    }
}
