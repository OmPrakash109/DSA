package LinkedList;

import java.util.Scanner;

public class RotateRightByK
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        LinkedList10 ll = new LinkedList10();

        String[] input = sc.nextLine().split(" ");
        for(int i = 0; i < input.length; i++)
        {
            ll.insert(Integer.parseInt(input[i]));
        }
        System.out.println("OG LL");
        ll.print(ll.head);

        System.out.println("\nEnter the number of right shifts you want to do in the LinkedList (k value): ");
        int k = sc.nextInt();

        ll.head = ll.rotateRightByK(ll.head, k);
        System.out.println("LL after k right circular right shifts: ");
        ll.print(ll.head);
    }
}

class LinkedList10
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

    void print(Node head)
    {
        //base case
        if(head == null) return;
        System.out.print(head.val + " ");
        //recursive case
        print(head.next);
    }

    Node rotateRightByK(Node head, int k)
    {
        if(head == null || head.next == null || k == 0) return head;    //Edge case - If list is empty, has 1 node, or k = 0 → just return head as-is.

        //1. first we get the last node(tail) and count the number of nodes simultaneously, and also do Normalization after this
        Node tail = head;
        int count = 1;                  //as for reaching to last tail, we are only traversing till last node, and not till temp != null which we do for counting the number of nodes, so we initialize count with 1 instead of 0
        while(tail.next != null)
        {
            tail = tail.next;
            count++;
        }

        if(k > count)   //Normalizing k (Mod Operation) as for example, rotating k = 12 times on a list of 5 nodes is same as rotating k = 2 times.
        {
            k = k%count;
        }

        //2. then we are making the list circular by connecting current tail to head
        tail.next = head;


        //3. then we reach to count - k position node and point 'head' to it's next node  (which would be new head node) and then point its next to null(making it tail node)

        //when we rotate right by k, the last k elements come to the front, so the new tail is at position count - k from the start.
        //as consider, ll = 1 2 3 4 5 and k = 2
        //so, after rotating right by k = 2, ll = 4 5 1 2 3
        //means, count - k = 5 - 2 = 3, 3rd node will be new tail
        int c = count - k;

        tail = head;    //assigning tail to head again to do fresh iteration

        for(int i = 1; i < c; i++)  //as tail = head, so we tail is already pointing to first node, so we should start iteration from i = 1
        {                               //and we move c - 1 steps to land on the new tail which lies just before new head.
            tail = tail.next;           //same like to reach to 'pos - 1' position, we start n from 1 as n = 1 (because there also our temp = head, means points to first node) and move until n becomes equal to pos - 1
        }

        head = tail.next;   //pointing head to tail.next which is new head of rotated list
        tail.next = null;   //breaking the loop by pointing tail to null

        //4. return head at last
        return head;
    }
}
