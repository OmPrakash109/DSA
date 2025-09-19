package ArrayList;

// AoA -   [[1], [1, 2], [1, 2, 3]]
// Index -   0      1        2
//arr.get(0) --> [1]
//arr.get(1) --> [1, 2].get(0) --> 1 and .get(1) --> 2
//arr.get(2) --> [1, 2, 3]

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListOfArrayList {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> a = new ArrayList<>();
        a.add(1);

        ArrayList<Integer> b = new ArrayList<>();
        b.add(1);
        b.add(2);

        ArrayList<Integer> c = new ArrayList<>();
        c.add(1);
        c.add(2);
        c.add(3);

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        list.add(new ArrayList<Integer>(a)); //whenever we add an ArrayList inside an ArrayList we use 'new' keyword (to generate the position) followed by 'ArrayList<data_type>(a)'
        list.add(new ArrayList<Integer>(b));
        list.add(new ArrayList<Integer>(c));

        //arr.size() --> number of rows inside array

        for(int i = 0; i < list.size(); i++)
        {
            for(int j = 0; j < list.get(i).size(); j++)     // print column element
            {
                System.out.print(list.get(i).get(j) + " ");
            }
            System.out.println();
        }

    }
}
