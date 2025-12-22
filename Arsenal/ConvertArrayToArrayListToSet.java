package Arsenal;

import java.util.*;

public class ConvertArrayToArrayListToSet
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] input = sc.nextLine().split(" ");
        System.out.println(Arrays.toString(input));

        //converting Array to ArrayList
        List<String> list = Arrays.asList(input);
        System.out.println(list);

        //converting ArrayList to HashSet (as to convert an array to set, we must first convert it into List)
        Set<String> set = new HashSet<>(list);
        System.out.println(set);    //Unlike Array and ArrayList, set doesn't maintain order so no fixed indices, BUT USEFUL FOR FASTER LOOKUP using set.contains(..)

        //CONVERTING ARRAY TO SET DIRECTLY (TO CONVERT ARRAY TO SET, WE MUST FIRST CONVERT ARRAY TO LIST AS PASS AS PARAMETER)
        Set<String> set1 = new HashSet<>(Arrays.asList(input));  //THIS DIRECT CONVERSION OF ARRAY TO LIST WHILE PASSING AS PARAMETER TO SET ONLY WORKS WHEN IT STORES VALUES OF TYPE 'String' or any non-primitive data type and not int or other primitive data type like double.
        System.out.println(set1);    //Unlike Array and ArrayList, set doesn't maintain order so no fixed indices BUT USEFUL FOR FASTER LOOKUP using set.contains(..)


    }
}
