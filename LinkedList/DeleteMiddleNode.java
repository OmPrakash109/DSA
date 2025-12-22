package LinkedList;

import java.util.Scanner;

public class DeleteMiddleNode
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList6 ll = new LinkedList6();

        String[] input = sc.nextLine().split(" ");
        for(int i = 0; i < input.length; i++)
        {
            ll.insert(Integer.parseInt(input[i]));
        }

        System.out.println("OG LinkedList: ");
        ll.print();
                                                            ////head is a POINTER VARIABLE
        ll.head = ll.deleteMiddleNode(ll.head);          //////////IF THE METHOD RETURNS head, THEN WE STORE IT IN ll.head, AND TO ACCESS THE (head) pointer variable OF THE LL USING THE OBJECT WE MADE TO ACCESS THE FIELDS AND METHODS OF LL CLASS////////////////////////////////////////////////////////
        System.out.println("\nLinkedList after deletion of Middle Node: ");     ////IF THE ABOVE FUNCTION WOULD RETURN A NODE INSTEAD OF HEAD POINTER VARIABLE, THEN WE WOULD STORE IN A VARIABLE OF TYPE "LinkedList.Node"
        ll.print();
    }
}

class LinkedList6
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

    void print()
    {
        if(head == null)
        {
            System.out.println("LL is empty.");
        }

        Node temp = head;
        while(temp != null)
        {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }
    Node deleteMiddleNode(Node head)
    {
        if(head.next == null)   //handling edge case for single node existence
        {
            head = null;
            return head;
        }
        Node slow = head;
        Node fast = head.next.next; //giving fast pointer, a one iteration HeadStart, so that when fast reaches end, then slow will be at one position behind middle, so that we can delete the middle node

        while(fast != null && fast.next != null)
        {
            slow = slow.next;
            fast = fast.next.next;
        }
        slow.next = slow.next.next; //finally now when slow points to pre-middle node, so we pointed slow to post-middle node, hence skipping middle node, thus deleting middle node for the linked list
        return head;
    }
}
