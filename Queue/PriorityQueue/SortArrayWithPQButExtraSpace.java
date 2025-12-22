package Queue.PriorityQueue;

import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Scanner;

public class SortArrayWithPQButExtraSpace
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];

        for(int i = 0; i < size; i++)
        {
            arr[i] = sc.nextInt();
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int num : arr)
        {
            pq.offer(num);
        }

        int index = 0;
        while(!pq.isEmpty())
        {
            arr[index++] = pq.poll();
        }

        System.out.println(Arrays.toString(arr));

    }
}

/*
Code behavior --

You insert all elements of the array into a PriorityQueue (pq.offer(num)).
Then you extract them one by one (pq.poll()) and overwrite the array.
Effectively, this is heap sort using Java's PriorityQueue.

Time Complexity --

Inserting n elements into a min-heap (Java PriorityQueue) takes O(n log n) in total, because each insertion is O(log n).
Removing n elements from the heap also takes O(n log n), as each poll() is O(log n).
✅ Total time complexity:
O(nlogn)+O(nlogn)=O(nlogn)

It would only be O(n) if the heap were built in linear time (which is possible with a heapify operation, but your code inserts one by one).

Space Complexity --

You are using a PriorityQueue to store all n elements, so the extra space is O(n).
The array itself doesn’t count as extra space.
✅ Space complexity: O(n)

Optimality --

Sorting in-place using Arrays.sort(arr) (which uses Dual-Pivot QuickSort for primitives in Java) is O(n log n) time and O(1) extra space (in-place).
So your method is not optimal in terms of space; it uses extra O(n) memory.
*/


/*
Time Complexity and Space Complexity Calculation-----------

1. Main method is usually ignored
When they ask time complexity (TC) or space complexity (SC), they mean the function or algorithm you wrote, not the main() method or boilerplate code for reading input/printing output.
Reason: The interviewer/OA is testing how efficiently your algorithm works, not how fast you can read input.

Example:

public class Solution {
    public int[] sortArray(int[] arr) {  // Focus only on this
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int num : arr) pq.offer(num);  // O(n log n)
        for (int i = 0; i < arr.length; i++) arr[i] = pq.poll();  // O(n log n)
        return arr;
    }

    public static void main(String[] args) {  // Ignore this for TC/SC
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.println(Arrays.toString(new Solution().sortArray(arr)));
    }
}

TC: O(n log n) → only the function sortArray()
SC: O(n) → only the extra space used in sortArray() (the PriorityQueue)
The main() method is just testing/reading input; its loops don’t count unless they are part of the algorithm itself.

2. When do you consider extra code?

Only if the interviewer explicitly says something like:
“Consider the entire program, including input reading, in your analysis.”
Very rare. Usually, you analyze only the algorithmic part.

3. Key takeaway

Focus on your function/method.
Ignore boilerplate like main() or I/O when reporting TC/SC in interviews or OAs.
Count loops, recursion, and extra data structures inside your algorithm.
*/
