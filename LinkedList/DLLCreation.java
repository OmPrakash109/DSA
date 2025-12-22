package LinkedList;

import java.util.Scanner;

public class DLLCreation
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DLinkedList ll = new DLinkedList();     //Instantiating the DLL class to use its methods
        System.out.println("Enter the number of nodes in the LL: ");
        int n = sc.nextInt();
        System.out.println("Enter node values: ");
        for(int i = 0; i < n; i++)
        {
            int val = sc.nextInt();
            ll.insert(val);
        }

        //Insert at specific position
        System.out.println("Enter Value and Position of the Node, to be inserted: ");
        int val = sc.nextInt();
        int pos = sc.nextInt();
        ll.insertAtPos(val, pos);

        //print both ways
        System.out.println("Left to Right Traversal");
        ll.printLR();
        System.out.println();
        System.out.println("Right to Left Traversal");
        ll.printRL();

        //delete from specific pos and print ll
        System.out.println("Enter the Position of the Node to be Deleted");
        int pos2 = sc.nextInt();
        ll.deleteFromPos(pos2);
        System.out.println("After deleting node from position " + pos2 + ", LL: ");
        ll.printLR();

        //delete node by its value and print ll
        System.out.println("Enter value of the Node to be deleted: ");
        int val2 = sc.nextInt();
        ll.deleteNodeByValue(val2);
        System.out.println("After deleting node with value: ");
        ll.printLR();


    }
}

class DLinkedList
{
    class Node
    {
        int data;
        Node prev;  //stores previous node's address/reference
        Node next;  //stores next node's address/reference

        Node(int data)
        {
            this.data = data;
            this.prev = null; //In java, by default, it'll be null even without assignment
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
        tail.next = newNode;    //one direction
        newNode.prev = tail;    //2nd direction
        tail = newNode;
    }


    //left to right traversal
    void printLR()
    {
        Node temp = head;
        while(temp != null)
        {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    //right to left traversal
    void printRL()
    {
        Node temp = tail;
        while(temp != null)
        {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }



    //Insert at head - PrePend
    void insertAtHead(int val)
    {
        Node newNode = new Node(val);
        newNode.next = head;
        newNode.next.prev = newNode;        //or head.prev = newNode
        head = newNode;
    }

    //Insert at specific position
    void insertAtPos(int val, int pos)
    {
        if(pos <= 0)
        {
            System.out.println("Invalid position.");
            return;
        }

        if(pos == 1)    //if it is 0-based ll, then first node will be at 0th position
        {
            insertAtHead(val);
            return;
        }

        Node newNode = new Node(val);
        int n = 1;    //if it is 0-based ll, then n will start from 0
        Node temp = head;
        while(n != pos-1 && temp != null)   //IMPORTANT TO CHECK 'temp != null' TO HANDLE CASES WHEN THE POSITION IS OUT OF THE BOUNDS.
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

        newNode.next = temp.next;
        newNode.next.prev = newNode;
        temp.next = newNode;
        newNode.prev = temp;
    }



    //Function to delete a node at head
    void deleteFromHead()
    {
        if(head == null)
        {
            System.out.println("LL is Empty");
            return;
        }
        head = head.next;
        if(head != null)        // In a doubly linked list, after updating head to head.next, you should also set head.prev to null (if head is not null). Otherwise, the new head's prev will still reference the old node, which can cause issues.
        {                       //and of course, for this update, if it node was only node, then head point to null, so we must check beforehand if it is not null then only we will point it to null
            head.prev = null;
        }
    }

    //Function to delete a node from tail
    void deleteFromTail()
    {
        if(head == null)
        {
            System.out.println("LL is empty.");
            return;
        }

        //if there is only 1 node, then delete that node as that is tail node as well
        if(head.next == null)
        {
            head = null;
        }

        Node temp = head;
        while(temp.next.next != null)       //reaching to a node just before tail node so that we can remove tail node
        {
            temp = temp.next;
        }

        temp.next = null;
    }

    //Function to delete a node by its position
    void deleteFromPos(int pos)
    {
        if(head == null)
        {
            System.out.println("LL is Empty.");
            return;
        }
        if(pos <= 0)
        {
            System.out.println("Invalid Position.");
            return;
        }
        if(pos == 1)        //if it is 0-based ll, then first node will be at 0th position
        {
            deleteFromHead();
            return;
        }

        Node temp = head;
        int n = 1;          //if it is 0-based ll, then n will start from 0
        while(n != pos - 1 && temp != null)     //Important to also check temp != null, as if temp becomes null while searching for pos - 1, means the linked list has ended and pos is not there in linked list. means the pos is out of the bounds of LL.
        {
            temp = temp.next;
            n++;
        }

        if(temp == null || temp.next == null)       //temp == null means we reach out of bounds but didn't found pos-1 and temp.next == null means we reached at end that is pos-1 but pos is just out of the bounds(consider pos-1 to be tail/last node) so pos is out of bounds), so in that case also, deletion is not possible
        {
            System.out.println("Position is out of bounds.");
            return;
        }

        //if we reached position just before 'pos', we will delete node at position 'pos' using 'temp' and make configure doubly connection
        //But as it is Doubly linked list, and we have to access temp.next.prev, and what if pos is tail(last node), so we must first check whether temp.next is not null then only we can do that
        temp.next = temp.next.next;     //delete the node
        if(temp.next != null)       //only set prev if we're not at the tail (means node we removed shouldn't be tail node whose next points to null)
        {
            temp.next.prev = temp;
        }
        else
        {
            tail = temp;            //optional: update tail pointer if needed
        }
    }

    void deleteNodeByValue(int val)
    {
        if(head == null)
        {
            System.out.println("LL is empty.");
            return;
        }

        //if the value is the first node itself, then we directly delete it as logic below searches for value from second node
        if(head.data == val)
        {
            head = head.next;
            if(head != null)        //should also set head.prev = null after updating head = head.next when deleting the head node by value. This ensures the new head's prev pointer does not reference the old node.
            {
                head.prev = null;
            }

            return;
        }


        Node temp = head;
        while(temp.next != null && temp.next.data != val)       //moving to node just before node with value = val. And also first check if temp.next exits, as if it does not exist that means value is not there in LL.
        {
            temp = temp.next;
        }

        if(temp.next == null)
        {
            System.out.println("Value is not there in LL.");
            return;
        }

        //if we reached position just before 'pos', we will delete node at position 'pos' using 'temp' and make configure doubly connection
        //But as it is Doubly linked list, and we have to access temp.next.prev, and what if pos is tail(last node), so we must first check whether temp.next is not null then only we can do that
        temp.next = temp.next.next;     //delete the node
        if(temp.next != null)       //only set prev if we're not at the tail
        {
            temp.next.prev = temp;
        }
        else
        {
            tail = temp;            //optional: update tail pointer if needed
        }
    }

}
