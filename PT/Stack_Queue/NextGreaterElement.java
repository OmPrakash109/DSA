package PT.Stack_Queue;

import java.util.Scanner;
import java.util.Stack;

public class NextGreaterElement
{
    public static int[] findNextGreaterElement(int[] arr)
    {
        int len = arr.length;
        int[] result = new int[len];
        Stack<Integer> st = new Stack<>();

        for(int i = len - 1; i >= 0; i--)   // make sure to write i-- as we are iterating the array backwards
            {
            while(!st.isEmpty() && st.peek() < arr[i])  //If stack is not empty and top of stack is less than the current iteration element of the array, then pop the top of the stack as for next greater element, we want a greater element at top of stack than the current iteration element
            {
                st.pop();
            }

            if(st.isEmpty())    //in case stack is empty, means there is no element greater than that element (means either current iterating element was last element or all elements after that, was smaller so popped from stack), so write -1 for that
            {
                result[i] = -1;
            }
            else    //if stack is not empty and top of stack is greater than current iterating element, so insert the stack top (which is technically the next greater element for the current iterating element) into the index position of the result array which is equivalent to index of current iterating element
            {
                result[i] = st.peek();
            }

            st.push(arr[i]);    //as last of each iteration, push the current iterating element on the stack for further operations in next iteration
        }
        return result;  //return the result array
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];

        for(int i = 0; i < size; i++)
        {
            arr[i] = sc.nextInt();
        }
        int[] result = findNextGreaterElement(arr);
        for(int i : result)
        {
            System.out.print(i+ " ");
        }
    }
}
