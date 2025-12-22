package LinkedList;

import java.util.Scanner;

public class ReversingEveryKNodes
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList11 ll = new LinkedList11();

        String[] input = sc.nextLine().split(" ");
        for (int i = 0; i < input.length; i++) {
            ll.insert(Integer.parseInt(input[i]));
        }
        ll.print(ll.head);

        System.out.println("\nEnter value of k (number of nodes you want to reverse in each group: ");
        int k = sc.nextInt();
        ll.head = ll.revEveryKNodes(ll.head, k);
        System.out.println("LL after possible reverses of k length: ");
        ll.print(ll.head);

    }
}

class LinkedList11
{
    class Node
    {
        int val;
        Node next;
        Node(int val)
        {
            this.val = val;
            this.next = null;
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

    void print(Node head)
    {
        if(head == null) return;
        System.out.print(head.val + " ");
        print(head.next);
    }

    Node revEveryKNodes(Node head, int k)   //head - start of current group of nodes, k - how many nodes we want to reverse in each group
    {
        Node prev = null;   //previous node during traversal
        Node curr = head;   //tracks the current node being reversed
        Node temp = null;   //holds the next node temporarily (to not lose access during reversal)

        //logic to reverse every k group of nodes by keeping count of traversed nodes
        int count = 0;
        while(curr != null && count != k)
        {
            temp = curr.next;   //saving the next node to current
            curr.next = prev;   //reversing the pointer
            prev = curr;    //moving prev forward
            curr = temp;    //moving curr forward
            count++;
        }

        /*
        * This is standard in-place reversal of k nodes.
        * At the end of the loop:
        * prev - new head of the reversed group
        * curr - points to the start of the next group
        * head - still points to the original first node, which is now the tail/end of the current reversed group
        * */

        if(exists(curr, k))
        {
            head.next = revEveryKNodes(curr, k);
        }
        else
        {
            head.next = curr;
        }

        /*
        * If there are at least 'k' more nodes, recursively call 'revEveryKNodes' on the rest of the list,
        * and link it to the end of the current reversed group(head.next).
        * If not, just connect the leftover nodes as-is(head.next = curr).
        * */

        return prev;    //'prev' is now the new head of the reversed group (becuase reversal  flips everything)

    }

    //Helper Function:
    boolean exists(Node curr, int k)
    {
        int count = 0;
        while(curr != null)
        {
            count++;    //first increment count as the below condition return true only if count == k so count should be incremented before the check
            if(count == k) return true; //so the loop checks for 'k' iterations only after k iterations + 1
            curr = curr.next;
        }
        return false;
    }

    /*
    * Checking if there are at least 'k' nodes starting from 'curr'.
    * Used before reversing the next group, to make sure it's safe
    * */
}
