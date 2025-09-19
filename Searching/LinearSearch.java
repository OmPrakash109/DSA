package Searching;

public class LinearSearch
{
    public static void main(String[] args) {
        int[] arr = {5,10,15,20,2,3,4,9,7,1};
        int n = 10;
        int key = 11;
        for(int i = 0; i < n; i++)
        {
            if(arr[i] == key)
            {
                System.out.println("Found at index: " + i);
                return;
            }
        }
        System.out.println("Not Found");
    }
}
