package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();

        while(sc.hasNext())  //hasNext() won't move until we input the value that's we store malware value also so that hasNext() can move further
        {
            int x = sc.nextInt();
            list.add(x);
//            if(sc.hasNextInt())
//            {
//                int x = sc.nextInt();
//                list.add(x);
//            }
//            else
//            {
//               String wrongInput = sc.next(); //Malware input
//            }
        }

        for(int i = 0; i < list.size(); i++)
        {
            System.out.print(list.get(i) + " ");
        }
    }
}

// to utilize this we have to use file handling in intelliJ
