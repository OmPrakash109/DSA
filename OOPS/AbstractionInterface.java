package OOPS;

interface Drinks
{
    void verifyHealthyDrink();
}

class Water implements Drinks
{
    public void verifyHealthyDrink()
    {
        //test PH
        System.out.println("Healthy Drink");
    }
}

class Pepsi implements Drinks
{
    public void verifyHealthyDrink()
    {
        //test PH
        System.out.println("Bad Drink");
    }
}

public class AbstractionInterface {
    public static void main(String[] args) {

        Drinks obj = new Water();
        obj.verifyHealthyDrink();

        Drinks obj2 = new Pepsi();
        obj2.verifyHealthyDrink();
    }
}
