package Dynamic_Programming.YT;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PascalsTriangle
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nRows = sc.nextInt();

        List<List<Integer>> ptRows = calcNRowsOfPT(nRows);
        System.out.println(ptRows);
    }

    public static List<List<Integer>> calcNRowsOfPT(int nRows)
    {
        List<List<Integer>> ptRows = new ArrayList<>();

        //base case
        ptRows.add(new ArrayList<>());
        ptRows.get(0).add(1);

        //building 2nd(1st index) to last row(nRows-1 th index) of pascal trianle
        for(int i = 1; i < nRows; i++)
        {
            List<Integer> row = new ArrayList<>();  //initialzed the ith row
            List<Integer> prevRow = ptRows.get(i-1);
            row.add(1);     //added 1 as first element (property of PT)

            for(int j = 1; j < i; j++)      //i = 1 as we already filled 0th index element and i < i as each row will have no. of elements as row number (here for 2nd row or 1st index, there will be 2 elements in the row but we have to put 1 in last row by default so we are putting till second last row by < and not <=)
            {
                row.add(prevRow.get(j) + prevRow.get(j-1));   //main logic of pascal triangle
            }

            row.add(1);     //adding last element of row as 1 (default in PT)
            ptRows.add(row);    //adding the created row in list of rows of pt
        }
        return ptRows;
    }
}
