package LinkedList;

//After insertion, the list looks like:
//  curr -> GCD -> temp -> ...

import java.util.Scanner;

public class GCDInsertion
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList2 ll = new LinkedList2();

        String input[] = sc.nextLine().split(" ");

        for(int i = 0; i < input.length; i++)
        {
            ll.insert(Integer.parseInt(input[i]));
        }

        System.out.println("Before GCD Insertion: ");
        ll.print();

        ll.gcdInsertion();
        System.out.println("After GCD Insertion: ");
        ll.print();

    }
}

class LinkedList2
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

    void insert(int val)
    {
        Node newNode = new Node(val);
        if(head == null)
        {
            head = newNode;
            return;
        }
        Node temp = head;
        while(temp.next != null)
        {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    void gcdInsertion()
    {
        Node curr = head;
        Node temp = curr.next;

        while(temp != null)
        {
            int value = GCD(curr.val, temp.val);    //calculating gcd of the 2 nodes
            Node newNode = new Node(value);         //Creating a node with value as gcd of two nodes
            newNode.next = temp;                    //inserting new node
            curr.next = newNode;                    //in between the 2 nodes
            curr = curr.next.next;                  //Move curr two steps forward (to skip over newly inserted GCD node)
            temp = temp.next;                       //Move temp one step forward
        }
    }

    int GCD(int a, int b)   //Euclid's Algorithm
    {
        if(b == 0) return a;
        return GCD(b, a%b);
    }

    void print()
    {
        Node temp = head;
        while(temp != null)
        {
            System.out.print(temp.val + "->");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
}
