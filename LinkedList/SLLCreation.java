package LinkedList;
import java.util.Scanner;

public class SLLCreation
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        //as LinkedList is a separate class present outside the main class, so create its object to access its data members and methods
        LinkedList ll = new LinkedList();       //Instantiating the LL class to use its methods
//        ll.insert(1);
//        ll.insert(2);
//        ll.insert(6);
//        ll.insert(3);
//        ll.insert(10);

        int val;
        while(true) //whenever we use, 'until' keyword, we use while loop, as here we are running while loop until val = -1
        {
            val = sc.nextInt();
            if(val == -1) break;
            else ll.insert(val);
        }
        ll.printLL();

    }
}

class LinkedList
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

    //Function to Insert at the end of the LinkedList
    void insert(int val)
    {
        Node newNode = new Node(val);   //to create a new node, we make it's object and to allocate memory to newly created node, use 'new' keyword
        if(head == null)
        {
            head = newNode;
            tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;    ////////AFTER POINTING CURRENT TAIL NODE'S next TO NEWLY INSERTED NODE, DON'T FORGET TO POINT TAIL NODE TO NEWLY INSERTED NODE AS TO MOVE TAIL NODE TO LAST NODE//////////////

//        Node temp = head;
//        while(temp.next != null)
//        {
//            temp = temp.next;
//        }
//        temp.next = newNode;

    }

    void printLL()
    {
        if(head == null)
        {
            System.out.println("LL is empty");
            return;
        }
        Node temp = head;
        while(temp != null)
        {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.print("NULL");
    }

}


