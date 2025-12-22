package LinkedList;

import java.util.Scanner;

public class InsertAtPosInLL
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList1 ll = new LinkedList1();     //Instantiating the LL class to use its methods
        int n = sc.nextInt();
        for(int i = 0; i < n; i++)
        {
            ll.insert(sc.nextInt());
        }

        int value = sc.nextInt();
        int pos = sc.nextInt();

        System.out.println("Before Insertion: ");
        ll.printLL();
        ll.insertAtPos(value, pos);
        System.out.println("\nAfter Insertion: ");
        ll.printLL();
    }
}

class LinkedList1
{
    class Node
    {
        int data;
        Node next;  //pointer to the next node

        Node(int val)
        {
            this.data = val;
            this.next = null;
        }
    }

    Node head = null; //pointer to the head node
    Node  tail = null;  //pointer to the tail node, used to skip the iteration till last part

    void insert(int val)
    {
        Node newNode = new Node(val);
        if(head == null)
        {
            head = newNode;
            tail = newNode;
            tail.next = head;   //as in Circular LinkedList, tail points to head
            return;
        }
        tail.next = newNode;
        tail = newNode;
        tail.next = head;   //as in Circular LinkedList, tail points to head

    }

    void printLL()
    {
        if(head == null)
        {
            System.out.println("LL is empty");
            return;
        }

        Node temp = head;
        do{
            System.out.print(temp.data + " ");
            temp = temp.next;
        }while(temp != head);
    }

    //Function to Insert at the beginning of the linkedlist, as head node
    void insertAtHead(int value)
    {
        Node newNode = new Node(value);
        newNode.next = head;
        head = newNode;

    }

    //Function to Insert node at position 'pos' of the linkedlist
    void insertAtPos(int value, int pos)
    {
        if(pos <= 0)
        {
            System.out.println("Invalid Position");
        }
        if(pos == 1)        //if it is 0-based ll, then first node will be at 0th position
        {
            insertAtHead(value);
            return;
        }

        Node newNode = new Node(value);
        int n = 1;      //if it is 0-based ll, then n will start from 0
        Node temp = head;
        while(n != pos-1 && temp != null)       //IMPORTANT TO CHECK 'temp != null' TO HANDLE CASES WHEN THE POSITION IS OUT OF THE BOUNDS.
        {
            temp = temp.next;
            n++;
        }

        //if temp becomes null, means we reached out of list while searching for 'pos', so it is not there in the cll
        //also if temp.next == null, means 'pos - 1' is last node, so pos is out of bounds in this case as well.
        if(temp == null || temp.next == null)
        {
            System.out.println("Position is out of bounds.");
            return;
        }

        //if we reached position just before 'pos', we will insert newNode at position 'pos' using 'temp'
        newNode.next = temp.next;
        temp.next = newNode;
    }

}
