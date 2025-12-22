package LinkedList;

import java.util.Scanner;

public class CheckPalindromeInLL
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        LinkedList7 ll = new LinkedList7();

        String[] input = sc.nextLine().split(" ");
        for(int i = 0; i < input.length; i++)
        {
            ll.insert(Integer.parseInt(input[i]));
        }
        System.out.println("Linked List: ");
        ll.print();

        boolean result = ll.isPalindrome(ll.head);
        System.out.println(result ? "Palindrome" : "Not a Palindrome");
    }
}

class LinkedList7
{
    //Node class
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

    //function to insert node in LL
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

    //function to print LL
    void print()
    {
        Node temp = head;
        while(temp != null)
        {
            System.out.print(temp.val + "->");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    //function to check Palindrome
    boolean isPalindrome(Node head)
    {
        //1. Find middle node - using fast-slow pointer approach - this approach handle both odd and even number of nodes on its own
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null)    //here order matters as if we check fast.next != null first, it'll throw error in case of odd number of nodes
        {
            slow = slow.next;
            fast = fast.next.next;
        }

        Node revHead = slow; //h2 will be head of 2nd reversed LL

        //2. Reverse the second half of LL - using 3 pointers approach (Node prev = null, curr = head, temp = null;)
        Node prev = null, curr = revHead, temp = null;
        while(curr != null)
        {
            temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }

        revHead = prev;  //as in 3 pointers approach, prev acts as head as it points to head node of reversed LL, so we stored prev address into h2 address

        //3. Compare the individual elements of the first half of LL with Reversed second half of LL
        Node temp1 = head;
        Node temp2 = revHead;
        while(temp2 != null)        //we are running util temp2 goes out of revered half, the first half will also point to 3 in 3rd iteration (for 1 2 3 2 1), as we are not splitting/breaking the list, left 2 would still point to 3(as it has 3's reference in its next pointer variable)
        {                                                   // so list become like this: 1 -> 2 -> 3 <- 2 <- 1, where 3 points to null
            if(temp1.val != temp2.val) return false;
            temp1 = temp1.next;
            temp2 = temp2.next;
        }
        return true;
    }

}