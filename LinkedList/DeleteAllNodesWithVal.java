package LinkedList;

import java.util.Scanner;

public class DeleteAllNodesWithVal
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        LinkedList12 ll = new LinkedList12();

        String[] input = sc.nextLine().split(" ");
        for(int i = 0; i < input.length; i++)
        {
            ll.insert(Integer.parseInt(input[i]));
        }
        ll.printLL();

        int val = sc.nextInt();
        ll.deleteAllNodesWithValue(val);
        ll.printLL();

    }
}

class LinkedList12
{
    class Node
    {
        int val;
        Node next;
        public Node(int val)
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

    void printLL()
    {
        if(head == null)
        {
            System.out.println("LL is Empty.");
            return;
        }
        Node temp = head;
        while(temp != null)
        {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    void deleteAllNodesWithValue(int val)
    {
        Node temp = head;

        //if head node value is also value then we first delete head node, and then move to below logic, which checks node for 'val' from 2nd node onwards
        if(head.val == val)
        {
            head = head.next;
        }
        
        while(temp.next != null)        //iterating till last node for searching for val to delete it. If value is found delete it then and there, else move to next node.
        {
            if(temp.next.val == val)        //we move to one node before node with value = val, so that we can delete it
            {
                temp.next = temp.next.next;
            }
            else
            {
                temp = temp.next;
            }
        }
    }

}
