package Strings_prev.StringBuilder;


public class StringBuilderBasics {
    public static void main(String[] args) {

        //Not Optimal
        String s = "";

        s = s + "a";
        s = s + "b";
        s = s + "c";

        System.out.println(s);

        // StringBuilder - add, insert, update, delete  ---  mutable string
        // on doing any modification on string by StringBuilder, points to the same string at same memory location each time
        //unlike string which points to different memory block on each modification as each modification makes the string a new string a different memory block
        //If in leetcode or anywhere where we have to return String then we'll write 'return str.toString()'
        StringBuilder str = new StringBuilder("");

        //append help us to join with other string
        str.append("a");
        str.append("b");
        str.append("c");
        System.out.println(str);
    }
}
