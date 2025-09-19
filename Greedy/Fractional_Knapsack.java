//package Greedy;
//
//import java.util.Scanner;
//
//public class Fractional_Knapsack
//{
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int[] value = new int[n];
//        int[] weight = new int[n];
//
//        for(int i = 0; i < n; i++)
//        {
//            value[i] = sc.nextInt();
//        }
//
//        for(int i = 0; i < n; i++)
//        {
//            weight[i] = sc.nextInt();
//        }
//        int k = sc.nextInt();
//
//        double res = knapsack(value,weight,k,n);
//        System.out.println("The max profit is: " + res);
//    }
//
//    public static double knapsack(int[] value, int[] weight, int k, int n)
//    {
//        Item[] arr = new Item[n];   //for storing each three as single component
//        for(int i = 0; i < n; i++)
//        {
//            arr[i] = new Item(value[i], weight[i], ((double)value[i]/weight[i]));
//        }
//
//        //sorting the Item elements on the basis of fractional part in decreasing/descending order (sorting loop variable things somewhat similar to selection sort)
//        for(int i = 0; i < n; i++)
//        {
//            for(int j = i+1; j < n; j++)
//            {
//                if(arr[i].fp < arr[j].fp)
//                {
//                    Item temp = arr[i];
//                    arr[i] = arr[j];
//                    arr[j] = temp;
//                }
//            }
//        }
//
//        double currWeight = 0, res = 0;
//        for(int i = 0; i < n; i++)
//        {
//            if(currWeight + arr[i].w <= k)  //if true, add complete element
//            {
//                res += arr[i].val;
//                currWeight += arr[i].w;
//            }
//            else
//            {
//                double rem = k-currWeight;
//                res += rem * arr[i].fp;
//                break;  //MANDATORY to break after taking the fractional part so that there is no further iterations as knapsack is already full"
//            }
//        }
//        return res;
//    }
//
//}
//
////we can use comparator also
//
//class Item  //creating a single class for storing the three elements as a single component
//{
//    int val,w;
//    double fp;  //fp - fractional profit - profit per weight
//
//    Item(int val, int w, double fp)
//    {
//        this.val = val;
//        this.w = w;
//        this.fp = fp;
//    }
//}
//
//
//4
//
//488
//785945546555555555555555555555555555555555555555