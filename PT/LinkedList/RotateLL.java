package PT.LinkedList;

import java.util.Scanner;

class Nodee
{
    int data;
    Nodee next;
    public Nodee(int data)
    {
        this.data = data;
        next = null;
    }
}

public class RotateLL
{
    //fun to insert a node at the end of the ll
    public static Nodee insertAtEnd(Nodee head, int data)
    {
        Nodee newNode = new Nodee(data);

        if(head == null)
        {
            return newNode;
        }

        Nodee temp = head;
        while(temp.next != null)
        {
            temp = temp.next;
        }

        temp.next = newNode;
        return head;
    }

    //fun to print the ll
    public static void printLinkedList(Nodee head)
    {
        if (head == null)
        {
            System.out.println("Linked list is empty.");
            return;
        }

        Nodee temp = head;
        while(temp != null)
        {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    //fun to find nth node for new head of node and new end node
    public static Nodee findNthNode(Nodee head, int last)
    {
        Nodee temp = head;

        int count = 0;
        while(count != last)
        {
            temp = temp.next;
            count++;
        }
        return temp;
    }

    //fun to rotate the linked list (circular right rotation by k times)
    public static Nodee rotatedLinkedList(Nodee head, int k)
    {
        Nodee tail = head; //made a tail pointer (initialized with head) which will go the end node so that we can connect last node to first node
        int len = 0;    //to store the length of the ll so that we can reach to nth/last node of the rotated linked list by doing len - k;

        while(tail != null)
        {
            len++;
            tail = tail.next;
        }

        if(len % k == 0) return head;  // if we have to do number of rotations that is multiple of length means we will again get the ll in same order, so directly return head (edge case)

        k = len % k; // if k not is multiple of length then also modulate it with len to get the actual number of rotations that will change the order

        tail.next = head; //first pointing last node to first node

        //(len - k)th will be the last node
        Nodee newLastNode = findNthNode(head, len-k);

        head = newLastNode.next;
        newLastNode.next = null;

        return head;
    }

    public static void main(String[] args)
    {
        Nodee head = null;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of nodes in the linked list: ");
        int n = sc.nextInt();

        for(int i = 0; i < n; i++)
        {
            int data = sc.nextInt();
            head = insertAtEnd(head, data);
        }

        System.out.println("Original Linked List: ");
        printLinkedList(head);

        System.out.println("Enter the number of rotations: ");
        int k = sc.nextInt();

        head = rotatedLinkedList(head, k);

        System.out.println("Rotated Linked List: ");
        printLinkedList(head);
    }
}
