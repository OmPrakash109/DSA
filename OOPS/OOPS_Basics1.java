package OOPS;


class Student
{   //If we make a data memeber static then, there will happen 2 magic:
    // 1 - all object will share same data for this data member and all will have the latest given value, means if we make a data member static then other objects will have the same value
    // 2 - no need to create object to utilize its properties, can directly call using the Class name itself
    // Full class will have same value
    static String name;

    // non-static (they will not share anything)
    int age;
}

public class OOPS_Basics1 {
    public static void main(String[] args) {

        Student obj1 = new Student();
        Student obj2 = new Student();

        // . (dot operator) - use properties of object
        // assigning values to data members using object obj1 which will be the values corresponding to the same object.
        obj1.name = "Manoj";
        obj1.age = 23;

        System.out.println(obj1.name);
        System.out.println(obj1.age);

        System.out.println(obj2.name);   //default string value - null - but will print "Manoj" as the data member name is static so shared with obj2 as well
        System.out.println(obj2.age);     //default int value - 0

        obj1.name = "Saksham";          //If we change the value of a static data member using a object then that value will be pointed to by all other objects for that data member as it is static

        System.out.println(obj1.name);
        System.out.println(obj2.name);

        System.out.println(Student.name);      //static data members can be directly called using class name
    }
}
