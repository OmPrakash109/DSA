package PrepInsta.Day_2.OOPS;

public class ClassObjectEx
{
    // 'static' keyword allows us to access different properties of the same class without creating the object for the class
    static String name = "Operation Placement";

    public static void main(String[] args)
    {
        House krishna = new House();    //object is an instance of a class (which is a blueprint within which we define data members and methods) which helps to access the data members and methods of the class
        System.out.println(krishna.rest);
        System.out.println(krishna.water);

        System.out.println(name);
    }
}

class House
{
    String rest = "Bed";
    String water = "10L";
    String food = "Rice";
}
