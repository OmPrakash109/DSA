package Tree.BinaryTree;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class PathSum
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int val = sc.nextInt();
        TreeNode2 root = new TreeNode2(val);
        Queue<TreeNode2> q = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty())
        {
            TreeNode2 curr = q.poll();
            int l = sc.nextInt();
            if(l != -1)
            {
                TreeNode2 le = new TreeNode2(l);
                curr.left = le;
                q.offer(le);
            }
            int r = sc.nextInt();
            if(r != -1) {
                TreeNode2 ri = new TreeNode2(r);
                curr.right = ri;
                q.offer(ri);
            }
        }

        int targetSum = sc.nextInt();
        boolean res = isPathSum(root, targetSum);
        System.out.println(res);
    }

    static boolean flag = false;    //global variable flag as we have to use it inside isPathSum() as well as preOrder()
    public static boolean isPathSum(TreeNode2 root, int targetSum) //we have to find if a path exists from root to leaf such that the sum of all node's value equals to targetSum.
    {
        preOrder(root, targetSum, 0);   //we made a helper method 'preOrder' as in isPathSum() method, there are only 2 parameters but in recursion we have to pass 3rd parameter also which would be 'currSum' to track the current sum AND we created 'currSum' as parameter as we don't want to initialize currSum for every Recursion call but want to use 'currSum' previous value;
        return flag;        //and we used perOrder DFT as we have to add sum in 'currSum' on first visit of every node.
    }

    public static void preOrder(TreeNode2 curr, int targetSum, int currSum)
    {
        //base case
        if(curr == null) return;

        currSum += curr.data;
        if(curr.left == null && curr.right == null && currSum == targetSum)
        {
            flag = true;
            return;
        }

        //recursive cases
        preOrder(curr.left, targetSum, currSum);
        preOrder(curr.right, targetSum, currSum);

    }
}

class TreeNode2
{
    int data;
    TreeNode2 left, right;
    TreeNode2(int data)
    {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

// Note: We do NOT subtract currSum after left recursion because it's passed by value (primitive int),
// so each recursive call gets its own copy and does not affect others.
// Subtraction or backtracking is only needed when using shared/mutable state like global variables or lists.
// So, You only need to backtrack (i.e., subtract or undo) if you're using shared/global state (e.g., global currSum or path lists) or mutable data structure like adding on Lists.