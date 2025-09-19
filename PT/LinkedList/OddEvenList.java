package PT.LinkedList;

import java.sql.SQLOutput;
import java.util.Scanner;

public class OddEvenList
{
    public static Node makeOddEvenList(Node head)
    {
        Node odd = head;
        Node even = head.next;
        Node evenHead = even;

        while(even != null && even.next!= null)
        {
            odd = even.next;
            even = even.next.next;

            odd = odd.next;
            even = even.next;

        }

        odd.next = evenHead;
        return head;
    }

    public static Node insertAtEnd(Node head, int data)
    {
        Node newNode = new Node(data);

        Node temp = head;

        while(temp.next != null)
        {
            temp = temp.next;
        }

        temp.next = newNode;
        return head;
    }

    public static void printLL(Node head)
    {
        Node temp = head;

        while(temp != null)
        {
            System.out.print(temp.data);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Node head = null;

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 0; i < n; i++)
        {
            int data = sc.nextInt();
            head = insertAtEnd(head, data);
        }
    }
}
