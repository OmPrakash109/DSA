package LinkedList;

import java.util.Scanner;

public class ReversingLL
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RevLinkedList ll = new RevLinkedList();

        String[] input = sc.nextLine().split(" ");
        for (int i = 0; i < input.length; i++) {
            ll.insert(Integer.parseInt(input[i]));
        }
        System.out.println("OG LL: ");
        ll.print();

        ll.head = ll.reversedLL(ll.head);           ////The method returns the head pointer variable, so we are storing it in a head pointer variable
        System.out.println("\nReversed LL: ");      //// and as it is defined inside the 'LinkedList' class, so we have to access it using its object which is 'll'
        ll.print();
    }
}

class RevLinkedList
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
            System.out.print(temp.val+ " ");
            temp = temp.next;
        }
    }

    Node reversedLL(Node head)
    {
        if(head == null || head.next == null) return head; //if LL is empty or only 1 node is there in LL, directly return head
        Node prev = null, curr = head, temp = null;
        while(curr != null)
        {
            temp = curr.next;
            curr.next = prev;

            //update all three pointers
            prev = curr;
            curr = temp;
        }
        return prev;    //as prev will be last which will be first node, so will act as head, as at the iteration when curr == null, prev will point to first node
    }
}