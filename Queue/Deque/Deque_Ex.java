package Queue.Deque;

import java.util.ArrayDeque;
import java.util.Deque;

public class Deque_Ex
{
    public static void main(String[] args) {
        Deque<Integer> dq = new ArrayDeque<>();     //both Queue and Deque can be implemented using ArrayDeque class

        dq.offer(1);      //by default, with .offer(), it adds at rear of Deque
        dq.offerFirst(3);
        dq.offerLast(5);
        System.out.println(dq);

        dq.poll();      //by default, with .poll(), it removes the front of Deque
        System.out.println(dq);
        dq.pollFirst();
        dq.pollLast();
        System.out.println(dq);

        dq.offer(4);
        System.out.println(dq.peek());

        System.out.println(dq.size());
        System.out.println(dq.isEmpty());

    }
}
