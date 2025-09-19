package TreeMap;

//Just remember that nextInt() doesn't consume the newline character,
//so if you plan to read a string afterward, you'll need to add scanner.nextLine() to consume the remaining newline:

import java.util.Collections;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class DescendingOrder
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        TreeMap<String, Integer> tm = new TreeMap<>(Collections.reverseOrder());       //If we take String as key then it'll print it in descending order of the ascii value of the input String
        int size = sc.nextInt();
        sc.nextLine();

        for(int i = 0; i < size; i++)
        {
            String key = sc.next();     //as if we use sc.nextLine(), we have to take each string input in separate line, not with integer so we used sc.next();
            int value = sc.nextInt();
            sc.nextLine();
            tm.put(key, value);
        }

        for(Map.Entry<String, Integer> me : tm.entrySet())
        {
            System.out.println(me.getKey() + " " + me.getValue());
        }

    }
}
