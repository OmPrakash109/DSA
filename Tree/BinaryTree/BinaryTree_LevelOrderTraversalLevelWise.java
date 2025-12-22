package Tree.BinaryTree;

import org.w3c.dom.Node;

import java.util.Scanner;
import java.util.Queue;
import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;

public class BinaryTree_LevelOrderTraversalLevelWise
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rootVal = sc.nextInt();
        TreeNodee root = new TreeNodee(rootVal);

        Queue<TreeNodee> q = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty())
        {
            TreeNodee curr = q.poll();

            int l = sc.nextInt();
            if(l != -1)
            {
                TreeNodee le = new TreeNodee(l);
                curr.left = le;
                q.offer(le);
            }

            int r = sc.nextInt();
            if(r != -1)
            {
                TreeNodee ri = new TreeNodee(r);
                curr.right = ri;
                q.offer(ri);
            }
        }

        List<List<Integer>> res = levelOrderLevelWise(root);
        System.out.println(res);


    }

    public static List<List<Integer>> levelOrderLevelWise(TreeNodee root)
    {
        List<List<Integer>> res = new ArrayList<>();
        Queue<TreeNodee> q = new LinkedList<>();
        if(root != null) q.offer(root);

        while(!q.isEmpty())
        {
            List<Integer> currLevel = new ArrayList<>();
            int size = q.size();

            for(int i = 0; i < size; i++)
            {
                TreeNodee curr = q.poll();
                currLevel.add(curr.val);

                if(curr.left != null)
                {
                    q.offer(curr.left);
                }
                if(curr.right != null)
                {
                    q.offer(curr.right);
                }
            }
            res.add(currLevel);
        }
        return res;
    }
}

class TreeNodee
{
    int val;
    TreeNodee left;
    TreeNodee right;

    TreeNodee(int val)
    {
        this.val = val;
        this.left = null;
        this.right = null;
    }
}
