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

        boolean result = ll.hasCycle(ll.head);          //the method returns a boolean value so we are storing in a variable of type 'boolean'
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
        Node slow = head;       //both slow and fast pointer, initially points to head node
        Node fast = head;

        while(fast != null && fast.next != null) // Always check fast != null before fast.next != null to avoid NullPointerException.
                                                // If fast is null, and you try to access fast.next, it will cause an error. This order ensures safe traversal, especially for lists with odd node counts.
        {
            slow = slow.next;           //slow pointer moves by 1 step
            fast = fast.next.next;      //fast pointer moves by 2 steps

            if(slow == fast)            //if both met/become equal/points to same reference, means there is a cycle, so return true, else we return false at last
            {
                return true;
            }
        }
        return false;
    }
}

