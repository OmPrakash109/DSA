package Sorting;


import java.util.Scanner;

public class BubbleSort
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        int count = 0; //If number of swap operations are asked
        //If n - 1 elements are sorted then entire array is sorted
        for(int i = 0; i < n-1; i++) //Iterations   (for array of size n, we do (n-1) iterations)
        {
            boolean isSorted = true;    //This is additional modification where if we found the array is sorted completely at any step, we break out of the loop

            //In every iteration we need to compare adjacent elements
            for(int j = 0; j < n-1-i; j++)    //as we are comparing baar baar so we use nested loop
            {
                if(arr[j] > arr[j+1])
                {
                    // interchange ~ swap
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    count++;            //Additional - if asked for number of swap operations
                    isSorted = false;
                }
            }
            if(isSorted)
            {
                break;
            }
        }

        for(int i = 0; i < n; i++)
        {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
        System.out.println(count);
    }
}


// n = 5
// 0 1 2 3 4  <-- Index
// 5 4 3 1 2 (We need to do < n-1) (i = 0)
// 4 3 2 1 5 (After 1 iteration) (We need to do < n-2)  (i = 1)
// 3 2 1 4 5 (After 2 iterations) (We need to do < n-3) (i = 2)
// 2 1 3 4 5 (After 3 iterations) (We need to do < n-4) (i = 3)
// 1 2 3 4 5 (After 4 iterations)
//so we subtracted i from n-1 in inner loop

//        Time complexity = O(n^2)