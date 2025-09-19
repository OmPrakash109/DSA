package LinkedList;

import java.util.Scanner;

public class RotateRightByK
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        LinkedList10 ll = new LinkedList10();

        String[] input = sc.nextLine().split(" ");
        for(int i = 0; i < input.length; i++)
        {
            ll.insert(Integer.parseInt(input[i]));
        }
        System.out.println("OG LL");
        ll.print(ll.head);

        System.out.println("\nEnter the number of right shifts you want to do in the LinkedList (k value): ");
        int k = sc.nextInt();

        ll.head = ll.rotateRightByK(ll.head, k);
        System.out.println("LL after k right circular right shifts: ");
        ll.print(ll.head);
    }
}

class LinkedList10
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

        while(tail.next != null)
        {
            tail = tail.next;
        }
        tail.next = newNode;
    }

    void print(Node head)
    {
        //base case
        if(head == null) return;
        System.out.print(head.val + " ");
        //recursive case
        print(head.next);
    }

    Node rotateRightByK(Node head, int k)
    {
        if(head == null || head.next == null || k == 0) return head;    //Edge case - If list is empty, has 1 node, or k = 0 → just return head as-is.

        //first we get the last node(tail) and count the number of nodes simultaneously
        Node tail = head;
        int count = 0;
        while(tail.next != null)
        {
            tail = tail.next;
            count++;
        }

        //then we are making the list circular by connecting current tail to head
        tail.next = head;

        if(k > count)   //Normalizing k (Mod Operation) as for example, rotating k = 12 times on a list of 5 nodes is same as rotating k = 2 times.
        {
            k = k%count;
        }

        //when we rotate right by k, the last k elements come to the front, so the new tail is at position count - k from the start.
        int c = count - k;

        tail = head;    //assigning tail to head again to do fresh iteration

        for(int i = 1; i < c; i++)  //we move c - 1 steps to land on the node just before new head.
        {
            tail = tail.next;
        }

        head = tail.next;   //pointing head to tail.next which is new head of rotated list
        tail.next = null;   //breaking the loop by pointing tail to null

        return head;    //finally returning head of final list
    }
}
