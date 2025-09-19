package Tree.BinaryTree;

/*-----Implementation of Binary Tree---------
1. Take one input and create a root node.
2. Create a Queue and add root node within the Queue.
3. Run a while loop untill the Queue doesn't become empty.     (Trick to get while condition - think of stopping condition of the while loop, so the opposite will be running condition)
4. Take curr from Queue. (by removing  front element of the Queue)
5. Take 2 inputs at a time as l and r.
6. Create Nodes for them.
7. Add l and r to 'curr' and also add them inside Queue.
8. Repeat until Queue doesn't become empty.

**Queue is an interface so they cannot be instantiated directly because they interfaces are abstract by nature so they are implemented by LinkedList class for instantiation.
Queue<Node> q = new LinkedList<>();

To maintain the order of access as it is as input order, means first we will add nodes to 1st created node and then to 2nd created node and so on, so we are going to create a 'Queue' DS to maintain the order of input.
Or, Bases on the order of creation of Nodes, we must push children, so used Queue.
Also we are adding in level-order fashion means BFS fashion so obviously we would be required to use Queue data structure to maintain the input order.
*/


import java.util.Scanner;
import java.util.Queue;
import java.util.LinkedList;

public class BinaryTree_Impl
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int val = sc.nextInt();
        TreeNode root = new TreeNode(val);

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty())
        {
            TreeNode curr = q.poll();
            int l = sc.nextInt();
            if(l != -1)
            {
                TreeNode le = new TreeNode(l);
                curr.left = le;
                q.offer(le);
            }

            int r = sc.nextInt();
            if(r != -1)
            {
                TreeNode ri = new TreeNode(r);
                curr.right = ri;
                q.offer(ri);
            }
        }
    }
}

class TreeNode
{
    int data;
    TreeNode left, right;
    TreeNode(int data)
    {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}