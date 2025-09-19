package PrepInsta.Day_2.OOPS;

public class Encapsulation
{
    public static void main(String[] args)
    {
        Account obj = new Account();
        System.out.println(obj.name);   //can access public attribute directly
//        System.out.println(obj.accountNum);   //can't access private attribute directly but with the help of getter() method
        System.out.println(obj.getAccountNum());

        obj.name = "Placement Operation";   //can modify/update the public attributes directly
        System.out.println(obj.name);
//        obj.accountNum = "9876543";   //can't modify/update the private attributes directly but with the help of setter() method.
        obj.setAccountNum("9999999987");
        System.out.println(obj.getAccountNum());
    }
}

class Account
{
    private String accountNum = "1231243535";
    public String name = "Operation Placement";

    //getter() method is used to access the private attributes
    public String getAccountNum()
    {
        return accountNum;
    }

    //setter() method is used to modify/update the private attributes
    public void setAccountNum(String accountNum)
    {
        this.accountNum = accountNum;
    }
}

