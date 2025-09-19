package Sorting;

import java.util.Scanner;

public class Selection_Sort
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        //Selection Sort : n-1 (iterations)
        for(int i = 0; i < n-1; i++)
        {
            //find the smallest element and it's index
            int smallestElement = arr[i];   //for each iteration, assuming ith element to be the smallest element
            int index = i;

            for(int j = i+1; j < n; j++)
            {
                if(arr[j] < smallestElement)
                {
                    smallestElement = arr[j];   // 'Select'ing the Smallest element for the current ith iteration
                    index = j;
                }
            }

            //place this element to it's correct position
            int temp = arr[i];
            arr[i] = arr[index];
            arr[index] = temp;
        }

        for(int i : arr)
        {
            System.out.print(i + " ");
        }
    }
}


//        TC - O(n^2) }    |    SC = O(1) as we didn't use any DS for the sorting

// 0 1 2 3 4 (n = 5)
// 5 4 3 2 1 (i = 0) (smallest element will come at ith index which is = 0, displayed at next)
// 1 4 3 2 5 (i = 1) (second smallest element will come at ith index = 1)
// 1 2 3 4 5 (i = 2) (third smallest element)
