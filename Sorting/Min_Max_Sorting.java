package Sorting;
//1 5 2 4 7 3 6
//-> 1 7 2 6 3 5 4
//Ob - Even indices - Ascending order
//      Odd indices - Descending order
public class Min_Max_Sorting
{
    public static void main(String[] args) {
        int[] arr = {5,3,1,6,7,2,4};
        int n = 7;
        for(int i = 0; i < n; i++)
        {
            for(int j = i+1; j < n; j++)
            {
                if(i%2==0)
                {
                    if(arr[i] > arr[j])
                    {
                        int temp = arr[i];
                        arr[i] = arr[j];
                        arr[j] = temp;
                    }
                }
                else
                {
                    if(arr[i] < arr[j])
                    {
                        int temp = arr[i];
                        arr[i] = arr[j];
                        arr[j] = temp;
                    }
                }
            }
        }
        for(int i : arr)
        {
            System.out.print(i + " ");
        }
    }
}
