package LinkedList;

import java.util.Scanner;

public class CLLCreation
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CLinkedList ll = new CLinkedList();
        int n = sc.nextInt();
        for(int i = 0; i < n; i++)
        {
            int val = sc.nextInt();
            ll.insert(val);
        }
        ll.printLL();
    }
}

class CLinkedList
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
        Node newNode = new Node(val);   //to create a new node, we make it's object and to allocate memory to newly created node, use 'new' keyword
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


}


