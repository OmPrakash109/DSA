package LinkedList;

import java.util.Scanner;

public class RemoveNthFromEndOfLL
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList8 ll = new LinkedList8();

        String[] input = sc.nextLine().split(" ");
        for(int i = 0; i < input.length; i++)
        {
            ll.insert(Integer.parseInt(input[i]));
        }

        System.out.println("Enter position of node from end, to be deleted: ");
        int n = sc.nextInt();

        System.out.println("OG LL: ");
        ll.print();

        ll.head = ll.removeNthFromEnd(ll.head, n);      ////DON'T FORGET TO PASS THE VALUE 'n' ALONG WITH HEAD OF THE LinkedList, 'head' POINTER VARIABLE(BY ACCESSING IT USING LINKEDLIST CLASS OBJECT 'll' THAT WE MADE) AND STORE THE RETURN VALUE ALSO IN A 'head' POINTER VARIABLE
        System.out.println("\nNew LL: ");
        ll.print();
    }
}

class LinkedList8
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
    Node tail = null;               ////**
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
        tail = newNode;                 ////****

    }

    void print()
    {
        Node temp = head;
        while(temp != null)
        {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }

    Node removeNthFromEnd(Node head, int n)
    {
        if(head == null) return null;

        //1. count size of the linkedlist
        Node temp = head;
        int size = 0;
        while(temp != null)
        {
            size++;
            temp = temp.next;
        }

        //Edge cases
        if(n > size)
        {
            if (n > size) {
                System.out.println("Invalid position " + n + " (size = " + size + ")");
                return head;
            }
            return head;        //if the position to be deleted from end lies outside, then instead of returning 'null' return the 'head' itself to leave the list unchanged
        }

        if(n == size)           //if the position of node to be deleted is equal to size of the linkedlist, means we have to delete the head of the ll
        {
            head = head.next;       //e.g. if ll = 1 2 3 4 5 and n = 5, so we have to delete 5th node from end which is 1, and which is head, so directly delete the head node
            return head;
        }

        //Now main logic:
        //Using two pointer to create a Gap (Gap method), so that when 2nd pointer reaches end node, 1st pointer will be just behind the nth position, so can directly delete nth position
        Node temp1 = head;
        Node temp2 = head;

        //Creating Gap by moving 2nd pointer
        int count = 0;                  //*****using counter to create gap by incrementing counter until it becomes equal to 'n' value (which is position of node from last)*****************************
        while(count != n)
        {
            temp2 = temp2.next;
            count++;
        }

        //Moving the two pointers(with gap) till 2nd pointer reaches end so the 1st pointer reaches behind nth node
        while(temp2.next != null)
        {
            temp1 = temp1.next;
            temp2 = temp2.next;
        }

        temp1.next = temp1.next.next; //finally removing nth node by pointing 1st pointer to which is at (n-1)th node to (n+1)th node
        return head;
    }
}

/*
Time Complexity:

You compute size first: O(n).
Then you traverse again with two pointers: O(n).
So total: O(2n) = O(n).

Space Complexity:

No extra arrays; only a few pointers.
O(1) auxiliary space (besides call stack).

*/

/*
The truly optimal way is to skip the size computation. You can do everything in one pass by simply starting fast at head and moving it n steps first.
If fast==null after that, you’re deleting the head. Otherwise, proceed with slow/fast.
That’s the pattern LeetCode’s official solution shows:

Node dummy = new Node(0);
dummy.next = head;
Node first = dummy, second = dummy;
for (int i = 0; i <= n; i++) first = first.next;  // move first n+1 steps
while (first != null) {
    first = first.next;
    second = second.next;
}
second.next = second.next.next;
return dummy.next;


Time: O(n) single pass
Space: O(1)

Interviewers expect the single-pass, dummy-node solution (it’s the canonical one).
It’s shorter, shows you know how to handle head deletion elegantly, and avoids double traversal.

*********************************************************************************
Just implement the function they’re asking for, using the provided ListNode class.
If you’re unsure, ask the interviewer: “Do you want me to implement the linked list structure as well, or just this function?”

That shows good communication skills too.
Recommendation --------------

Keep your logic but remove the “count size” phase.

Use a dummy head.

Implement the one-pass version:

Node removeNthFromEnd(Node head, int n) {
    Node dummy = new Node(0);
    dummy.next = head;
    Node first = dummy, second = dummy;

    // move first n+1 steps ahead so that second stops at node before target
    for (int i = 0; i <= n; i++) {
        if (first == null) return head; // n > size
        first = first.next;
    }
    while (first != null) {
        first = first.next;
        second = second.next;
    }
    second.next = second.next.next;
    return dummy.next;
}
*/