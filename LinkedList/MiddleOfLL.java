package LinkedList;

import java.util.Scanner;

//Assume A runs at 60 km/hr and B runs at 30 km/hr, so after 1 hour, A will be at 60th km and B will be at 30th km which is at half the distance of A,
// similarly, here when fast pointer reaches end of the list, slow pointer will be at middle of the list, so return slow

public class MiddleOfLL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList5 ll = new LinkedList5();

        String[] input = sc.nextLine().split(" ");
        for(int i = 0; i < input.length; i++)
        {
            ll.insert(Integer.parseInt(input[i]));
        }

        LinkedList5.Node middleNode = ll.middleNode();          ////AS THE METHOD RETURNS A NODE, SO WE STORE IT IN A VARIABLE OF type "LinkedList.Node",
        System.out.println("The middle node of the linked list is: " + middleNode.val);   //// as essentially it is of type "Node" but this user-defined type "Node" class is defined inside the "LinkedList" class, so we have to call that way//////
    }
}


class LinkedList5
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

    Node middleNode()
    {
        Node slow = head;       //both slow and fast pointer, initially points to head node
        Node fast = head;
        while(fast != null && fast.next != null)
        {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

}


