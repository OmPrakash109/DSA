package Arsenal;

import java.util.Scanner;

//Strings are Immutable means once a string is created in the memory, we can't add or delete something from it or modify it, for any modification we have to make a new string and it is time taking
//StringBuilder is a more optimised class of string.
//We can add or delete anything in very less time using StringBuilder
//so in coding questions where we have operations related to modifying the string, we use StringBuilder instead of String
//In Java, some part of code is stored in Stack memory and some part in Heap Memory, for example String str = "h", the name of the variable 'str' we get stored in stack and the value of the variable "h" will get stored in Heap memory and the str in stack memory will point to its value in heap memory
//In String, if we store "Hello" in String 'str', 'str' will first point to "H" and then "He" and then "Hel" then "Hell" then "Hello"(means each time str is different string as it is point to different memory location), and whenever anything gets added in heap memory, it takes some ms or microsec but this can add up to second if the program is large and we are doing many changes in the string, this can cause the user to wait more and can make the user experience bad.
//In StringBuilder, the 'str' will point to same location as it will do changes in the same string like "H", "He", "Hel", "Hell", "Hello" which optimizes time and space a bit.
//All the operations of String can be done in StringBuilder alongwith few additional handy methods that StringBuilder provides
// str will still be a string but of type StringBuilder

public class StringBuilderClass {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hey");
        System.out.println(sb);

        //char at index 0 (getting the character with .charAt(index) )
        System.out.println(sb.charAt(0));

        //set char at index 0 ( .setCharAt(index) replaces the character at that index)
        sb.setCharAt(0, 'K');
        System.out.println(sb);

        //inserting a character at an index, other characters shifts automatically ( .insert(index, character)  doesn't replaces the character at the index instead it shifts the other characters forward)
        sb.insert(0, 'L');
        System.out.println(sb);

        sb.insert(2, 'n');
        System.out.println(sb);

        //.detete(index1, index2) delete a character or a substring from index1 to index2(exclusive of index2 value)
        //deleting the 'n' that we inserted previously
        sb.delete(2,3);
        System.out.println(sb);

        //.append(string) - adds at the end
        sb.append("a");
        sb.append('b');
        System.out.println(sb);
        System.out.println(sb.length()); // can use .length() like string

        // .reverse() - reverses the string
        System.out.println(sb.reverse());

        System.out.println(sb.getClass().getSimpleName()); //checking the data type of 'sb' (in java, can check datatype of objects only)

        //reversing a string without using .reverse() method  (logic for technical interview)
        StringBuilder sb2 = new StringBuilder("Hello");
        System.out.println(sb2);
        for (int i = 0; i <= sb2.length()/2; i++) {
            int front = i;
            int back = sb2.length() - 1 - i;

            char frontChar = sb2.charAt(front);
            char backChar = sb2.charAt(back);

            sb2.setCharAt(front, backChar);
            sb2.setCharAt(back, frontChar);
        }

        System.out.println(sb2);






    }
}
