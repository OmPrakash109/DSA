package PrepInsta.DSA.Array;

import java.util.Arrays;

public class ArrayEx
{
    public static void main(String[] args)
    {
        String[] strArr = new String[5];    //by default, String[] array has 'null' values
        int[] nums = new int[5];    //by default, int[] array has '0's
        int[] arr = {1, 3, 5, 7};

        System.out.println((Arrays.toString(strArr)));  //to print an array directly, convert into String
        System.out.println(Arrays.toString(nums));
        System.out.println(Arrays.toString(arr));

        //Accessing the values
        System.out.println(arr[1]);

        //update the value
        arr[2] = 50;
        System.out.println(Arrays.toString(arr));

        // iterating over array
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }

        System.out.println();

        //2D arrays
        int[][] arr1 = new int[3][2];
        System.out.println(Arrays.toString(arr1));  //can print 2d array directly or it will show hashcode of memory address blocks

        for(int i = 0; i < arr1.length; i++)
        {
            for(int j = 0; j < arr1[0].length; j++)
            {
                System.out.print(arr1[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();

        //can print 2d array using 1 for loop as well but in each row in string format
        int[][] nums1 = {{1,2}, {3,4}, {5,6}};
        for(int i = 0; i < nums1.length; i++)
        {
            System.out.println(Arrays.toString(nums1[i]));
        }

        System.out.println();
        System.out.println();


        //3D array
        int[][][] arr2 = new int[3][2][3];
        for(int i = 0; i < arr2.length; i++)
        {
            for(int j = 0; j < arr2[0].length; j++)
            {
                System.out.println(Arrays.toString(arr2[i][j]));
            }
        }

    }
}
