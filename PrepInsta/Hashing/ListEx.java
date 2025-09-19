package PrepInsta.Hashing;

import java.util.ArrayList;
import java.util.Arrays;

public class ListEx
{
    public static void main(String[] args) {

        //creation of list
        ArrayList<Integer> list = new ArrayList<>();

        //adding values
        list.add(1);
        list.add(2);
        list.add(3);

        //size of the list
        System.out.println(list.size());

        //getting values or iterating
        for(int i = 0; i < list.size(); i++)
        {
            System.out.println(list.get(i));
        }

        //printing the list directly
        System.out.println(list);

        //update the list
        list.set(2, 5);
        System.out.println(list);

        //remove the value from list
        list.remove(2); //can store the removed value as well as it returns the removed value
        System.out.println(list);

        //deleting all the elements/clearing the whole list
        list.clear();
        System.out.println(list);

        //converting list to an array
        System.out.println(Arrays.toString(list.toArray()));
    }
}
