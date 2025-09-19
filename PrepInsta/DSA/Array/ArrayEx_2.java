package PrepInsta.DSA.Array;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayEx_2 {
    public static void main(String[] args) {
        //Taking array size input
        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();
        int[] arr = new int[size];

        for(int i = 0; i < size; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println(Arrays.toString(arr));
    }
}
