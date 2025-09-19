package PT.LinkedList;

//After any operation on a Linked List, return the new 'head' as with head only, we can access the whole ll and check for the changes

import java.util.Scanner;

//Node class for Linked list
class Node
{
    int data;
    Node next;

    public Node(int data)
    {
        this.data = data;
        next = null;
    }
}

public class ReverseLL
{
    //Function to insert a node at the end of the linked list
    public static Node insertAtEnd(Node head, int data)
    {
        Node newNode = new Node(data);

        // If the list is empty, make the new node the head
        if(head == null) // handling the case when the list is empty (head is null)
        {
            return newNode;
        }

        Node temp = head;
        while(temp.next != null)    //just in insertion in this ll, we put temp.next != null, else in other things like traversing/printing or reversing, we check till temp != null to work with the inner entity and then stop
        {
            temp = temp.next;
        }

        temp.next = newNode;  //pointing the last node to the newNode/inserting the newNode at the end
        return head;    //returning head as for every iteration in linked list, head is the starting point
    }

    //Function to print the linked list
    public static void printLinkedList(Node head)
    {
        Node temp = head;   //copied head pointer to temp pointer so that head value doesn't change and we can use temp for iteration

        if(head == null)
        {
            System.out.println("The linked list if empty.");
            return;
        }

        while(temp != null)
        {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    //Function to reverse the linked list
    public static Node reverseLinkedList(Node head)
    {
        Node prev = null;   //we initialized prev as null as for first node, it doesn't have any previous node
        Node curr = head;   //we initialized current node with head (same as temp) to start iteration from begining
        Node front = null; //we initialized next node with null also, as there may or may not be next node

        while(curr != null)
        {
            front = curr.next;  //store/preserve the next node address so that when we point curr node to prev node, we can use it making new curr node
            curr.next = prev;   //reverse the link (point curr node to prev node)

            prev = curr;    //after reversing the link, move prev to current and current to front and repeat the same until reaches last node i.e. until curr node passes last node and become null
            curr = front;
        }
        return prev;    //returned 'prev' as at the end of the reversion, prev will be pointing to the last node, so it will act as head of the node from other side
    }

    public static void main(String[] args)
    {
        Node head = null;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of nodes in the linked list: ");
        int n = sc.nextInt();

        //for loop to take n number of inputs at a time -- like 10 20 30 40 50
        for(int i = 0; i < n; i++)
        {
            int data = sc.nextInt();
            head = insertAtEnd(head, data); //storing the insertion result (which returns head) into head as for next iteration also, the iteration of ll should start from head
        }

        System.out.println("Original Linked List: ");
        printLinkedList(head);

        head = reverseLinkedList(head); //reverse linked list function will also return head but this head would be the reverse head i.e. it will be pointing to last element and the direction of arrows will reverse for all nodes/reversed

        System.out.println("Reversed Linked List: ");
        printLinkedList(head);
    }
}
