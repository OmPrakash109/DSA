package LinkedList;

import java.util.Scanner;

public class DeletionInLL
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList3 ll = new LinkedList3();     //Instantiating the LL class to use its methods

//        while(sc.hasNextInt())
//        {
//            int val = sc.nextInt();
//            ll.insert(val);
//        }

        String[] input = sc.nextLine().split(" ");
        for(int i = 0; i < input.length; i++)
        {
            ll.insert(Integer.parseInt(input[i]));
        }

//        //deleting through position of the node from beginning
//        int pos = sc.nextInt();
//
//        System.out.println("Before Deletion: ");
//        ll.print();
//
//        ll.delAtPos(pos);

//        System.out.println("\nAfter Deletion: ");
//        ll.print();


        //deleting through the value of the node
        int value = sc.nextInt();

        System.out.println("Before Deletion: ");
        ll.print();

        ll.deleteNodeWithValue(value);

        System.out.println("After Deletion: ");
        ll.print();


    }
}

class LinkedList3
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
        System.out.println();
    }

    //Function to delete from the beginning/head of the LL
    void delAtHead()
    {
        if(head == null)
        {
            System.out.println("Empty");
            return;
        }
        head = head.next;
    }

    //Function to delete from the end/tail of the LL
    void delAtTail()
    {
        if(head == null)
        {
            System.out.println("Empty");
            return;
        }
        Node temp = head;

        while(temp.next.next != null)
        {
            temp = temp.next;
        }
        temp.next = null;
    }

    //Function to delete from given position of the LL
    void delAtPos(int pos)
    {
        if(head == null)
        {
            System.out.println("Empty");
            return;
        }
        if(pos <= 0)
        {
            System.out.println("Invalid Position");
            return;
        }
        if(pos == 1)        //if it is 0-based ll, then first node will be at 0th position
        {
            delAtHead();
            return;
        }

        int n = 1;      //if it is 0-based ll, then n will start from 0
        Node temp = head;
        while(n != pos - 1 && temp != null)     //IMPORTANT TO CHECK 'temp != null' TO HANDLE CASES WHEN THE POSITION IS OUT OF THE BOUNDS.
        {
            temp = temp.next;
            n++;
        }

        if(temp == null || temp.next == null)       //temp == null means we reach out of bounds but didn't found pos-1 and temp.next == null means we reached at end that is pos-1 but pos is just out of the bounds(consider pos-1 to be tail/last node) so pos is out of bounds), so in that case also, deletion is not possible
        {
            System.out.println("Position is out of bounds.");
            return;
        }

        //if we reached position just before 'pos', we will delete node at position 'pos' using 'temp'
        temp.next = temp.next.next;

    }

    //Function to delete a node by its value
    void deleteNodeWithValue(int value)
    {
        if(head == null){
            System.out.println("LL is Empty.");
            return;
        }

        //if 1st node is to be deleted
        if(head.val == value) head = head.next;

        //if any node other than head is to be deleted
        Node temp = head;
        while(temp.next != null && temp.next.val != value)      //we are going to a node just before the node with 'value' so, first we must check if next node is not null then only we will check for its value or else it will throw error
        {
            temp = temp.next;           //moving temp to a position just before the node with 'value'
        }

        if(temp.next == null){      //If in above while loop, if temp.next  becomes null, means data is not available, so log is and return.
            System.out.println("Data is not available.");
            return;
        }

        temp.next = temp.next.next;     //deleting node with 'value' from by joining its previous node to its next node directly.
    }
}
