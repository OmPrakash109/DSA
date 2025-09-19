package Sorting;

//Time Complexity - O(nlogn) same as Merge sort

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class In_Built_Sorting
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];
        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
            list.add(arr[i]);
        }

        Arrays.sort(arr);
        Collections.sort(list);

        for(int i = 0; i < n; i++)
        {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        for(int i : list)
        {
            System.out.print(i + " ");
        }
    }
}
