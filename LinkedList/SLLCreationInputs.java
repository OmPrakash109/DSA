package LinkedList;
import java.util.Scanner;

public class SLLCreationInputs
{
    public static void main(String[] args)
    {
        Scanner sc =  new Scanner(System.in);
        LinkedListt ll = new LinkedListt();     //Instantiating the LL class to use its methods

//        //Input Type - 1 --> 2 5 1 6 -1
//        int val;
//        while(true)
//        {
//            val = sc.nextInt();
//            if(val == -1) break;
//            ll.insert(val);
//        }
//        ll.print();


//        //Input Type - 2 --> 3 2 5 1 10 N
            while(true)
            {
                String input = sc.next();
                if(input.equals("N")) break;
                ll.insert(Integer.parseInt(input));
            }
            ll.print();


//        //Input Type - 3 --> 1 5 2 6 3 NULL
//        String[] input = sc.nextLine().split(" ");
//        int len = input.length;
//        for(int i = 0; i < len; i++)
//        {
//            ll.insert(Integer.parseInt(input[i]));
//        }
//        ll.print();


//        //Input Type - 4 --> 2 5 2 6 11 -51
//        int val;
//        while(true)
//        {
//            val = sc.nextInt();
//            if(val == -51) break;
//            ll.insert(val);
//        }
//        ll.print();


//        //Input Type - 5 --> 7
//        //                   4 2 15 6 1 6 10
//        int n = sc.nextInt();
//        for(int i = 0; i < n; i++)
//        {
//            ll.insert(sc.nextInt());
//        }
//        ll.print();
    }
}

class LinkedListt {
    class Node {
        int val;
        Node next;

        public Node(int val) {
            this.val = val;
            this.next = null;
        }
    }

    Node head = null;

    void insert(int val) {
        Node newNode = new Node(val);
        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    void print()
    {
        if(head == null)
        {
            System.out.println("List is empty");
        }

        Node temp = head;
        while(temp != null)
        {
            System.out.print(temp.val + "->");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
}
