//package BST;
//
//import org.w3c.dom.Node;
//
//import java.util.Scanner;
//
//public class BST_Implementation
//{
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        Node root = null;
//        while(true)
//        {
//            int val = sc.nextInt();
//            if(val == -1) break;
//
//            root = insert(root, val);
//        }
//        inorder(root);
//
//    }
//}
//
//public static Node insert(Node curr, int val)
//{
//    if(curr == null)
//    {
//        return new Node(val);
//    }
//    else if(curr.data > val)
//    {
//        curr.left = insert(curr.left,val);
//    }
//    else
//    {
//        curr.right = insert(curr.right, val);
//    }
//    return curr;
//}
//
//public static void inorder(Node curr)
//{
//    if(curr == null) return;
//    inorder(curr.left);
//    System.out.print(curr.data + " ");
//    inorder(curr.right);
//}
//
//class Node
//{
//    int data;
//    Node left, right;
//    Node(int data)
//    {
//        this.data = data;
//        this.left = null;
//        this.right = null;
//    }
//}
