package PT.LinkedList;

import java.util.Scanner;

class Node1
{
    int data;
    Node1 next;
    public Node1(int data)
    {
        this.data = data;
        next = null;
    }
}

public class MergeSortedLL
{
    public static Node1 mergeLL(Node1 head1, Node1 head2)
    {
        Node1 dummyNode = new Node1(-1);  //whenever the question involves creation of a new linked list, use the concept of "dummy" node, that is initialized with -1 and at last return dummyNode.next which will be the head of the new linked list
        Node1 temp = dummyNode;  //here temp poiner is used for the traversal in the newly linked, linked list

        Node1 t1 = head1;    //for traversing through ll1
        Node1 t2 = head2;    //for traversing through ll2

        while(t1 != null && t2 != null)     //start iterating through the two lists, till any of the list ends AND since we have to stop as soon as any of the list end, so we are using AND &&
        {
            if(t1.data < t2.data)   //if first list's current data is smaller than second
            {
                temp.next = t1; // link/point temp to the samller one
                temp = t1;  //move temp to the next node of the new list
                t1 =t1.next;    //move t1 also at the next node of list1 so that now it can compare the next node's data
            }
            else
            {
                temp.next = t2;
                temp = t2;
                t2 = t2.next;
            }
        }
        if(t1 != null) temp.next = t1;  //In case t2 ended(reached null) and t1 still has nodes left, then directly point temp to rest of the nodes of t1 as they are already in sorted order, hence completing the list
        if(t2 != null) temp.next = t2;  //same with t2 as with t1

        return dummyNode.next;  //as dummyNode.next points to the first node, so it acts as head node, so returned it
    }


    public static Node1 insertAtEnd(int data, Node1 head)
    {
        Node1 newNode = new Node1(data);

        if(head == null) return newNode;

        Node1 temp = head;
        while(temp.next != null)
        {
            temp = temp.next;
        }

        temp.next = newNode;
        return head;
    }

    public static void printLinkedList(Node1 head)
    {
        if(head == null)
        {
            System.out.println("Linked list if empty.");
        }

        Node1 temp = head;
        while(temp != null)
        {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args)
    {
        Node1 head1 = null;
        Node1 head2 = null;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the first linked list: ");
        int n1 = sc.nextInt();

        for(int i = 0; i < n1; i++)
        {
            int data = sc.nextInt();
            head1 = insertAtEnd(data, head1);
        }

        System.out.println("First Linked List: ");
        printLinkedList(head1);

        System.out.println("Enter the number of elements in the second linked list: ");
        int n2 = sc.nextInt();

        for(int i = 0; i < n2; i++)
        {
            int data = sc.nextInt();
            head2 = insertAtEnd(data, head2);
        }

        System.out.println("Second Linked List: ");
        printLinkedList(head2);

        Node1 head3 = mergeLL(head1, head2);
        System.out.println("Merged Linked List: ");
        printLinkedList(head3);

    }
}


/*

The algorithm:

1. Creates a dummy node to simplify the merging process
2. Compares elements from both lists and adds the smaller one to the result
3. Continues until one list is exhausted
4. Appends any remaining elements from the non-empty list
5. Returns the merged list (excluding the dummy node)

*/