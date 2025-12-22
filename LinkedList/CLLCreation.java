package LinkedList;

import java.util.Scanner;

public class CLLCreation
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CLinkedList ll = new CLinkedList();     //Instantiating the CLL class to use its methods
        System.out.println("Enter number of nodes: ");
        int n = sc.nextInt();
        if(n == 0){
            System.out.println("LL is empty.");
            return;
        }

        System.out.println("Enter value of node: ");
        for(int i = 0; i < n; i++)
        {
            int val = sc.nextInt();
            ll.insert(val);
        }
        System.out.println("Nodes in CLL: ");
        ll.printLL();

//        System.out.println("Enter value and position of node, to be inserted: ");
//        int val = sc.nextInt();
//        int pos = sc.nextInt();
//        ll.insertAtPos(val,pos);
//        System.out.println("Nodes in CLL: ");
//        ll.printLL();
//
//        System.out.println("Enter position of the node to be deleted: ");
//        int pos2 = sc.nextInt();
//        ll.deleteFromPos(pos2);
//        System.out.println("Nodes in CLL after Deletion: ");
//        ll.printLL();

        System.out.println("Enter value of the node, to be deleted: ");
        int val2 = sc.nextInt();
        ll.deleteNodeByValue(val2);
        System.out.println("Nodes in CLL after Deletion: ");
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

//        //if insertion without tail poitner
//        Node temp = head;
//        while(temp.next != head)
//        {
//            temp = temp.next;
//        }
//        newNode.next = temp.next;
//        temp.next = newNode;
    }

    //method to insert a node at first position/head node of ll - In Circular Linked List, Insertion at position 1( as head node ) and at the end/last position (as tail node) requires some special things, which was not there in singly LL.
    void insertAtHead(int val)
    {
        Node newNode = new Node(val);
        if(head == null)
        {
            head = tail = newNode;
            tail.next = head;
            return;

        }
        newNode.next = head;
        head = newNode;

        tail.next = head;       //as it is CLL, so if head changes so last node must point to new head to maintain circularity
    }

    //method to insert a node with some value 'val' at position 'pos' of the cll
    void insertAtPos(int val, int pos)
    {
        if(pos <= 0)
        {
            System.out.println("Invalid Position");
            return;
        }

        if(pos == 1)    //if ll would be 0-based, them first node will be at 0th position
        {
            insertAtHead(val);
            return;
        }

        //if pos is anything >= 2 (for 0-based >=1), we use following logic
        Node newNode = new Node(val);
        //iterate to 1 position just before the position 'pos'
        int n = 1;      //if it was 0-based cll, then n = 0
        Node temp = head;

//        In most textbook and interview contexts, circular linked lists do NOT “wrap around” for insertion.
        //So write insertion at position logic like, if position is beyond last pos, it should display "Out of Bounds" message.
        //Traverse until position-1 or until we loop  back to end
        while(n != pos - 1 && temp.next != head)
        {
            temp = temp.next;
            n++;
        }

        //If we reached last node (which points to head) and couldn't find 'pos - 1' position, means pos is out of bounds of CLL.
        if(temp.next == head)
        {
            System.out.println("Position is out of bounds of the CLL.");
            return;
        }

        //No need to check below conditions as in CLL, temp or temp.next can never be null
        //if temp becomes null, means we reached out of list while searching for 'pos', so it is not there in the cll
        //also if temp.next == null, means 'pos - 1' is last node, so pos is out of bounds in this case as well.
//        if(temp == null || temp.next == null)
//        {
//            System.out.println("Position is out of bounds of the CLL.");
//            return;
//        }

        //otherwise, when got valid 'pos - 1', insert new node
        newNode.next = temp.next;       //This also covers inserting at end, where last node would point to head;
        temp.next = newNode;

    }


    //method to delete first node/head node of CLL
    void deleteFromHead()
    {
        if(head == null)
        {
            System.out.println("LL is Empty.");
            return;
        }
        head = head.next;
        tail.next = head;   //KEY DIFFERENCE FROM SLL AND DLL: as it is CLL, so it head changes than tail will point to new head to maintain circularity
    }

    //method to delete a node by its position in CLL
    void deleteFromPos(int pos)
    {
        if(head == null)
        {
            System.out.println("LL is empty.");
            return;
        }

        if(pos <= 0)
        {
            System.out.println("Invalid Position.");
            return;
        }

        if(pos == 1)        //if it would be 0-based CLL, then first node will be at pos = 0
        {
            deleteFromHead();
            return;
        }

        //otherwise if position is anythings >= 2
        int n = 1;      //if it would be 0-based CLL, then n = 0;
        Node temp = head;

        while(n != pos - 1 && temp.next != head)        //we traverse until we reach one pos before that pos, or if we reach end node and couldn't find pos, so in that case, it would mean than pos is not there in CLL
        {
            temp = temp.next;
            n++;
        }

        if(temp.next == head)
        {
            System.out.println("Position is out of bounds of CLL.");
            return;
        }

        //otherwise means we got before pos to be deleted, so we delete it
        temp.next = temp.next.next;     //it automatically handles case if the pos to be deleted is last/tail node
    }


    //method to remove/delete node by its value
    void deleteNodeByValue(int val)
    {
        if(head == null)
        {
            System.out.println("LL is Empty.");
            return;
        }

        //if it is first/head node
        if(head.data == val)
        {
            head = head.next;
            tail.next = head;    //IMPORTANT - IN CLL, if head changes, then we must point last/tail node to new head to maintain the circularity AND IT IS tail.next = head;
            return;
        }

        //Otherwise if the node with value 'val' lies anywhere after first/head node, we go 1 position just before node with 'val' to delete it
        Node temp = head;
        while(temp.next.data != val && temp.next != head)
        {
            temp = temp.next;
        }

        //if we reached temp.next == head, means at last node, and couldn't find temp.next.data which is equal to 'val', means there is no node in the CLL whose value = 'val'
        if(temp.next == head)
        {
            System.out.println("Value is not found in the CLL.");
            return;
        }

        //once we reach just before node with 'val', we finish it
        temp.next = temp.next.next;
    }

    void printLL()
    {
        if(head == null)
        {
            System.out.println("LL is empty");
            return;
        }

        Node temp = head;
        //Special way to print nodes in CLL
        do{
            System.out.print(temp.data + " ");
            temp = temp.next;
        }while(temp != head);

        System.out.println();
    }


}


