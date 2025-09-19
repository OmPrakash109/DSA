package Arsenal;


import java.util.Scanner;
import java.util.ArrayList;

public class ArrayList_Collection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();
//        while(sc.hasNextInt())
//        {
//            int num = sc.nextInt();
//            list.add(num);
//        }
// Not used here - The hasNextInt() method keeps waiting for more input and does not stop even after pressing Enter because it's continuously looking for another integer input. To handle the input dynamically and stop on pressing Enter, you'll need to change the logic for reading inputs.
//**********************
//Used here - The issue is with the while(sc.hasNextInt()) loop. The hasNextInt() method keeps waiting for more input and does not stop even after pressing Enter because it's continuously looking for another integer input. To handle the input dynamically and stop on pressing Enter, you'll need to change the logic for reading inputs.
//Here’s an updated version of your code where the input ends when the user presses Enter without providing any input (i.e., an empty line):

        // Reading the input as a line and splitting into numbers
        String input = sc.nextLine();

        // Split the input string by spaces and add numbers to the list
        String[] numbers = input.split(" ");

        for(String num : numbers)
        {
            if(!num.isEmpty())      // When the string is empty, means its a new line means user has pressed enter, so stop taking further input
            {
                list.add(Integer.parseInt(num));
            }
        }

        //Printing the list of elements
        for(int ele : list)
        {
            System.out.print(ele + " ");
        }

//        Explanation:
//        The input is now read as a whole line using sc.nextLine().
//        The line is split using split(" "), which splits the input by spaces.
//        Each split part is converted into an integer and added to the ArrayList.
//        Finally, the elements of the list are printed.
    }
}

