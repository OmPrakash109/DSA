package PrepInsta.Day_2.OOPS;

interface Mother
{
    void intro();
}

interface Father
{
    void discipline();
}

interface ForDefault
{
    //concrete methods was not possible before java 8 after java 8,
    // we can use 'default' keyword to define concrete methods in 'interface'
    default public void money()
    {
        System.out.println("5 Lakhs");
    }
}

//Multiple Inheritance
class Child3 implements Mother, Father, ForDefault //methods declared in interface are abstract methods by default and must be defined in it's child class/es
{
    public void intro()
    {
        System.out.println("Hey this is coming from mother class");
    }

    public void discipline()
    {
        System.out.println("Hey this is coming from father class");
    }
}


public class InterfacesEx_Multiple_Inheritance{
    public static void main(String[] args)
    {
        Child3 obj = new Child3();
        obj.intro();
        obj.discipline();
        obj.money();
    }
}
