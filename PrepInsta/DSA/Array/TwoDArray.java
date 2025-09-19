package PrepInsta.DSA.Array;

import java.util.Arrays;
import java.util.Scanner;

public class TwoDArray
{
    static int sum(int[][] nums)
    {
        int sum = 0;
        for(int i = 0; i < nums.length; i++)
        {
            for(int j = 0; j < nums[i].length; j++)
            {
                sum += nums[i][j];
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int r = sc.nextInt();
        System.out.println("Enter the number of columns: ");
        int c = sc.nextInt();

        int[][] arr = new int[r][c];
        for(int i = 0; i < r; i++)
        {
            for(int j = 0; j < c; j++)
            {
                System.out.println("Enter the value for arr[" + i + "][" + j +"]: ");
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.print("[");
        for(int i = 0; i < r; i++)
        {
            System.out.print(Arrays.toString(arr[i]) + ", ");
        }
        System.out.println("]");

        int result = sum(arr);
        System.out.println(result);

    }
}

//Time complexity and Space complexity for sum() method
//TC - O(rc) or O(mn) or O(n^2) if square matrix
//SC - O(1) as we are not making any new DS inside sum() method
