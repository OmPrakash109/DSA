package Searching;

public class BinarySearch
{
    public static void main(String[] args) {
        int[] arr = {1,5,6,7,9,12,15,16,18,20,21};
        int key = 1;
        int n = 11;
        int l = 0, h = n-1;

        while(l<=h)
        {
            int mid = (l+h)/2;
            if(arr[mid] == key)
            {
                System.out.println("Found at index: " + mid);
                return;
            }
            else if(arr[mid] < key) l = mid+1;
            else h = h - mid-1;
        }
        System.out.println("Not Found.");
    }
}
