package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListBasics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();

        //add() --> add element to ArrayList
        list.add(1);
        list.add(2);
        list.add(3);

        //size --> size of ArrayList
        System.out.println(list.size());

        for(int i = 0; i < list.size(); i++)
        {
            //a[i] --> ith element
            //arr.get(i) --> ith element
            System.out.print(list.get(i) + " ");
        }
        System.out.println();
        list.remove(2); //.remove(x) removes the element at index x

        for(int i = 0; i < list.size(); i++)
        {
            System.out.print(list.get(i) + " ");
        }

    }
}
