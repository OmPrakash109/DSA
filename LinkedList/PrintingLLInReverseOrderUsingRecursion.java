package LinkedList;

import java.util.Scanner;

public class PrintingLLInReverseOrderUsingRecursion
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList9 ll = new LinkedList9();

        String[] input = sc.nextLine().split(" ");
        for (int i = 0; i < input.length; i++) {
            ll.insert(Integer.parseInt(input[i]));
        }
        System.out.println("OG LL: ");
        ll.print(ll.head);

        System.out.println("\nPrinting LL in Reverse Order: ");
        ll.revPrint(ll.head);
    }
}

class LinkedList9
{
    class Node
    {
        int val;
        Node next;
        Node(int val)
        {
            this.val = val;
            this.next = next;
        }
    }

    Node head = null;
    Node tail = null;

    void insert(int val)
    {
        Node newNode = new Node(val);
        if(head == null)
        {
            head = newNode;
            tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }

    //printing LinkedList using Recursion
    void print(Node head)   //head is passed as parameter
    {
        //Base Case
        if(head == null) return;

        System.out.print(head.val + " ");

        //Recursive Case
        print(head.next);
    }

    //printing LL in reverse order using Recursion, it is easy to print LL in rev using Recursion as, first we can store all nodes, and then start printing before end of recursion call(while backtracking)
    void revPrint(Node head)
    {
        if(head == null) return;        //base case

        revPrint(head.next);        //recursive case

        System.out.print(head.val + " ");   //printing the head's value after recursive call stacks gets full for given Linkedlist, so that it starts popping nodes from top which stores last nodes to first nodes
    }

}


