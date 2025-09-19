package OOPS;

class A2
{
    int age;
    void print()
    {
        age = 5;
        System.out.println("Class A");
    }
}

class B2 extends A2
{
    //Method Overriding
    void print()          //If we have same function in child class and parent class
    {                       //then Child class function is preferred
        age = 10;
        System.out.println("Class B");
    }
}




public class InheritanceEx4 {
    public static void main(String[] args) {
        B2 obj = new B2();
        obj.print();
        System.out.println(obj.age);

        A2 obj2 = new B2();  //as B2 class is inheriting class A2 so we can make its object and allocate memory of object of B2 class by initializing Class A2
    }

}
