package Arsenal;

import java.util.Scanner;

public class ArrayInputNoSizeGiven
{
    public static void  main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        String[] strArr = sc.nextLine().split(" ");

        int len = strArr.length;
        int[] arr = new int[len];

        for(int i = 0; i < len; i++)
        {
            arr[i] = Integer.parseInt(strArr[i]);
        }

        for(int i : arr)
        {
            System.out.print(i + " ");
        }
    }
}
