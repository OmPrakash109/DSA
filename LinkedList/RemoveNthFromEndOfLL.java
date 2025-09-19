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

        ll.head = ll.removeNthFromEnd(ll.head, n);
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
        //Edge case - if there is only 1 node, so no matter what 'n' is, remove that 1 node by pointing head to null and returning head
        if(head.next == null)
        {
            head = null;
            return head;
        }

        //Using two pointer to create a Gap, so that when 2nd pointer reaches end node, 1st pointer will be just behind the nth position, so can directly delete nth position
        Node p1 = head;
        Node p2 = head;

        //Creating Gap by moving 2nd pointer
        int count = 0;
        while(count != n)
        {
            p2 = p2.next;
            count++;
        }

        if(p2 == null)  //Edge case - if p2 already reached null, means number of elements is smaller than the gap, so delete/remove head in this case
        {
            head = head.next;
            return head;
        }

        //Moving the two pointers(with gap) till 2nd pointer reaches end so the 1st pointer reaches behind nth node
        while(p2.next != null)
        {
            p1 = p1.next;
            p2 = p2.next;
        }

        p1.next = p1.next.next; //finally removing nth node by pointing 1st pointer to which is at (n-1)th node to (n+1)th node
        return head;
    }
}
