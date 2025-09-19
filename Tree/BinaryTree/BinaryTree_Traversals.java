package Tree.BinaryTree;

import java.util.Scanner;
import java.util.Queue;
import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;

public class BinaryTree_Traversals
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int val = sc.nextInt();
        TreeNode1 root = new TreeNode1(val);

        Queue<TreeNode1> q = new LinkedList<>();    //as while creation of tree, we add nodes level-order wise and we don't have to keep track of the previously added node, so we use Queue and not stack(recursion) and so it keeps adding until Queue doesn't become empty.
        q.offer(root);

        while(!q.isEmpty())
        {
            TreeNode1 curr = q.poll();

            int l = sc.nextInt();
            if(l != -1)
            {
                TreeNode1 le = new TreeNode1(l);
                curr.left = le;
                q.offer(le);
            }

            int r = sc.nextInt();
            if(r != -1)
            {
                TreeNode1 ri = new TreeNode1(r);
                curr.right = ri;
                q.offer(ri);
            }
        }

        //preOrder Traversal
        System.out.println("Preorder Traversal of the Tree: ");
        preOrder(root);
        System.out.println();

        //inOrder Traversal
        System.out.println("Inorder Traversal of the Tree: ");
        inOrder(root);
        System.out.println();

        //postOrder Traversal
        System.out.println("Postorder Traversal of the Tree: ");
        postOrder(root);
        System.out.println();

        //levelOrder Traversal
        System.out.println("Level Order Traversal of the Tree (in same line): ");
        levelOrder(root);
        System.out.println();

        //levelOrder Traversal (level-wise & storing instead of direct printing)
        System.out.println("Level Order Traversal of the Tree in level-wise order: ");
        List<List<Integer>> res =  levelOrderLevelWise(root);
        System.out.println(res);
    }

    public static void preOrder(TreeNode1 curr)     //As preorder traversal is a Depth First Traversal, so we need to keep track of prev node to get back, so we use stack means Recursion.
    {
        //base case
        if(curr == null) return;

        //recursive cases
        System.out.print(curr.data + " ");
        preOrder(curr.left);
        preOrder(curr.right);
    }

    public static void inOrder(TreeNode1 curr)      //As inorder traversal is a Depth First Traversal, so we need to keep track of the prev node to get back, so we use stack means Recursion.
    {
        //base case
        if(curr == null) return;

        //recursive cases
        inOrder(curr.left);
        System.out.print(curr.data + " ");
        inOrder(curr.right);
    }

    public static void postOrder(TreeNode1 curr)      //As postorder traversal is a Depth First Traversal, so we need to keep track of the prev node, so we use stack means Recursion.
    {
        //base case
        if(curr == null) return;

        //recursive cases
        postOrder(curr.left);
        postOrder(curr.right);
        System.out.print(curr.data + " ");
    }

    public static void levelOrder(TreeNode1 root)     //As level-order traversal is a Breadth First Traversal, so we don't need to keep track of the prev node and as we have to maintain and traverse in the order of input, in left to right precedence, so we use Queue.
    {                                                 //In level-order traversal method, we kept the parameter name as 'root' and not 'curr' unlike preorder/inorder/postorder as in level-order, only main root is considered root during whole traversal.
        Queue<TreeNode1> q = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty())
        {
            TreeNode1 curr = q.poll();

            System.out.print(curr.data + " ");

            if(curr.left != null)
            {
                q.offer(curr.left);
            }
            if(curr.right != null)
            {
                q.offer(curr.right);
            }
        }
    }


    public static List<List<Integer>> levelOrderLevelWise(TreeNode1 root)
    {
        List<List<Integer>> res = new ArrayList<>();
        Queue<TreeNode1> q = new LinkedList<>();
        if(root != null) q.offer(root);     //edge case - as if root is null means there is no tree so output should be empty [], so in this case, control won't enter into while loop and at end return [] list;

        while(!q.isEmpty()) //while loop as we don't know the number of iterations till queue becomes empty
        {
            List<Integer> list = new ArrayList<>();
            int n = q.size();

            for(int i = 0; i < n; i++)  //for loop as we know the number of iterations for each level which is same as size of the Queue.
            {
                TreeNode1 curr = q.poll();
                list.add(curr.data);

                if(curr.left != null) q.offer(curr.left);
                if(curr.right != null) q.offer(curr.right);
            }

            res.add(list);
        }
        return res;
    }
}

class TreeNode1
{
    int data;
    TreeNode1 left, right;
    TreeNode1(int data)
    {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}
