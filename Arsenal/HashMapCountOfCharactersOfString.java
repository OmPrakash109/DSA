package Arsenal;

import java.util.Map;
import java.util.Scanner;
import java.util.HashMap;

public class HashMapCountOfCharactersOfString { //key-value pair

    public static void countOfCh(String str) {
        char[] chArr = str.toCharArray();

        HashMap<Character, Integer> countChar = new HashMap<Character, Integer>();  //keys in hashmap are unique
        for (char ch : chArr) {                      //For primitive data type, we use Integer, Character, Boolean, Float etc. (are called wrapper class)
            if(countChar.containsKey(ch)) {
                countChar.put(ch, countChar.get(ch) + 1);
            } else {
                countChar.put(ch, 1);
            }
        }

        for (Map.Entry<Character, Integer> entry : countChar.entrySet()) {  //.entrySet() gives the set of key-value pairs
            System.out.println(entry.getKey() + " " + entry.getValue()); //Map.Entry is an interface which provides methods like .getKey() and .getValue()
        }

        System.out.println(countChar);
        System.out.println(countChar.entrySet());

//        countChar.remove(2)// .remove() is used to remove the key-value pair from map
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        countOfCh(str);
    }
}
