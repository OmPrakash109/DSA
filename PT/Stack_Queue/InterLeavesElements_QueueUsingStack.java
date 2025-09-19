package PT.Stack_Queue;

//print first element from first half and first element from second half, continue till any half ends
// Input: [1, 2, 3, 4, 5, 6]
// Output: [1, 4, 2, 5, 3, 6]

/*
S1: push first half into stack
S2: pop the pushed elements from stack and add back to queue (will be added from back side)
S3: poll from queue and add to the queue itself
S4: now again, push first half of current queue into stack (stack was empty at this point)
S5: finally add into queue - one popped element of stack and one polled element of queue till stack is empty
*/

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class InterLeavesElements_QueueUsingStack
{
    public static Queue<Integer> printInterleaves(Queue<Integer> q)
    {
        Stack<Integer> st = new Stack<>();
        int n = q.size();

        for(int i = 0; i < n/2; i++)
        {
            st.push(q.poll());
        }

        while(!st.isEmpty())
        {
            q.offer(st.pop());
        }

        for(int i = 0; i < n/2; i++)
        {
            q.offer(q.poll());
        }

        for(int i = 0; i < n/2; i++)
        {
            st.push(q.poll());
        }

        while(!st.isEmpty())
        {
            q.offer(st.pop());
            q.offer(q.poll());
        }
        return q;
    }

    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements in the queue: ");
        int n = sc.nextInt();
        for(int i = 0; i < n; i++)
        {
            q.offer(sc.nextInt());
        }

        Queue<Integer> result = printInterleaves(q);
        for(int i : result)
        {
            System.out.print(i + " ");
        }
    }
}
