package LinkedList;

import java.util.Scanner;

public class CycleDetectionInLL
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList4 ll = new LinkedList4();

        String[] input = sc.nextLine().split(" ");
        for(int i = 0; i < input.length; i++)
        {
            ll.insert(Integer.parseInt(input[i]));
        }

        System.out.println("Enter position of Cycle");
        int pos = sc.nextInt();
        ll.formCycle(pos);

        boolean result = ll.hasCycle(ll.head);
        System.out.println(result ? "Cyle Present" : "Cycle not present");
    }
}

class LinkedList4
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

    void formCycle(int pos)
    {
        if(head == null){
            System.out.println("Linked List is empty.");
        }
    }



    boolean hasCycle(Node head)
    {
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null) // here the priority matters in this AND(&&) operator, as for odd number of nodes, if we first check fast.next = null, it will throw error
        {
            slow = slow.next;
            fast = fast.next.next;  //we're giving 1 head start to fast pointer

            if(slow == fast)
            {
                return true;
            }
        }
        return false;
    }
}

