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
        int rootVal = sc.nextInt();       //taking first value as input and making root node with it
        TreeNode1 root = new TreeNode1(rootVal);

        Queue<TreeNode1> q = new LinkedList<>();   //making a Queue and adding root node in it(as SEEDING)
        q.offer(root);  //SEEDING

        while(!q.isEmpty())   //running while loop until its empty.
        {
            TreeNode1 curr = q.poll();     //polling front of Queue.

            int l = sc.nextInt();       //taking first value after popping curr node, as input
            if(l != -1)                 //if that value is not -1(null), make TreeNode1 with it and add it as curr node's left child node and also offer it into Queue so that it can have child nodes (if in input)
            {
                TreeNode1 le = new TreeNode1(l);
                curr.left = le;
                q.offer(le);
            }

            int r = sc.nextInt();     //taking second value after popping curr node, as input
            if(r != -1)             //if that value is not -1(null), make TreeNode1 with it and add it as curr node's right child node and also offer it into Queue so that it can have child nodes (if in input)
            {
                TreeNode1 ri = new TreeNode1(r);
                curr.right = ri;
                q.offer(ri);
            }
        }

        System.out.println("BFS Traversal/Level-Order traversal: ");
        List<Integer> bfs = doLevelOrder(root);     // List is an object (non-primitive), so when passed to a method, modifications (add/remove) affect the same list. Changes persist across recursive calls until the list is explicitly cleared or reset (as in backtracking)
        System.out.println(bfs);

        System.out.println("Preorder Traversal: ");
        List<Integer> preorder = doPreorder(root);      // List is an object (non-primitive), so when passed to a method, modifications (add/remove) affect the same list. Changes persist across recursive calls until the list is explicitly cleared or reset (as in backtracking)
        System.out.println(preorder);

        System.out.println("Inorder Traversal: ");
        List<Integer> inorder = doInorder(root);        // List is an object (non-primitive), so when passed to a method, modifications (add/remove) affect the same list. Changes persist across recursive calls until the list is explicitly cleared or reset (as in backtracking)
        System.out.println(inorder);

        System.out.println("Postorder traversal: ");
        List<Integer> postorder = doPostorder(root);        // List is an object (non-primitive), so when passed to a method, modifications (add/remove) affect the same list. Changes persist across recursive calls until the list is explicitly cleared or reset (as in backtracking)
        System.out.println(postorder);

        System.out.println("BFS Traversal level-wise/Level-order traversal level-wise: ");      //to print all nodes of each level in a list, so list of lists for prints nodes of all levels
        List<List<Integer>> bfsLevelWise = doLevelOrderLevelWise(root);
        System.out.println(bfsLevelWise);
    }

    //bfs traversal/level-order traversal method
    public static List<Integer> doLevelOrder(TreeNode1 root)
    {
        List<Integer> bfs = new ArrayList<>();    //list to return bfs traversal order
        Queue<TreeNode1> q = new LinkedList<>();   //for BFS/level order traversal, we of course need Queue
        //for seeding, we also check an edge case, where tree is empty, so root would be null, so control won't go into while loop and at last, empty list would be returned
        if(root != null)
        {
            q.offer(root);    //SEEDING
        }

        //until Q become empty, keep polling its front
        while(!q.isEmpty())
        {
            TreeNode1 curr = q.poll();
            bfs.add(curr.val);      //add polled value to bfs list, as it is getting popped in bfs order

            if(curr.left != null)   //check if popped node's left is not null, then add it to Queue, so that it can be added to return list after its parent node (as done in bfs order)
            {
                q.offer(curr.left);
            }

            if(curr.right != null)    //check if popped node's right is not null, then add it to Queue, so that it can be added to return list after its parent's left node (as done in bfs order)
            {
                q.offer(curr.right);
            }
        }
        return bfs;
    }

    //preorder traversal method(which returns preoder traversal list)
    public static List<Integer> doPreorder(TreeNode1 curr)
    {
        List<Integer> preorder = new ArrayList<>();   //it is good practice to pass list as parameter, rather than declaring it as global
        preorderTraversal(curr, preorder);    //as preorder is a dfs traversal technique, so it traverse recursively, and when curr becomes null, we just return(backtrack), that's why we make separate preorder traversal method for performing preoder traversal
        return preorder;        // List is an object (non-primitive), so when passed to a method, a copy of its reference is passed,  so modifications (add/remove) affect the same list. Changes persist across recursive calls until the list is explicitly cleared or reset (as in backtracking)
    }

    //helper method for recursive preorder traversal, with void return type, for backtracking on encountering 'null', without doing anything extra
    public static void preorderTraversal(TreeNode1 curr, List<Integer> preorder)
    {
        //base case
        if(curr == null)
        {
            return;
        }

        //recursive cases
        preorder.add(curr.val);
        preorderTraversal(curr.left, preorder);
        preorderTraversal(curr.right, preorder);
    }

    //inorder traversal method which return inorder traversal list
    public static List<Integer> doInorder(TreeNode1 curr)
    {
        List<Integer> inorder = new ArrayList<>();    //it is good practice to pass list as parameter, rather than declaring it as global
        inorderTraversal(curr, inorder);        //as inorder is a dfs traversal technique, so it traverse recursively, and when curr becomes null, we just return(backtrack), that's why we make separate inorder traversal method for performing inorder traversal
        return inorder;             // List is an object (non-primitive), so when passed to a method, a copy of its reference is passed,  so modifications (add/remove) affect the same list. Changes persist across recursive calls until the list is explicitly cleared or reset (as in backtracking)
    }

    //helper method for recursive inorder traversal, with void return type, for backtracking on encountering 'null', without doing anything extra
    public static void inorderTraversal(TreeNode1 curr, List<Integer> inorder)
    {
        //base case
        if(curr == null)
        {
            return;
        }

        //recursive cases
        inorderTraversal(curr.left, inorder);
        inorder.add(curr.val);
        inorderTraversal(curr.right, inorder);
    }

    //postorder traversal method which return postorder traversal list
    public static List<Integer> doPostorder(TreeNode1 curr)
    {
        List<Integer> postorder = new ArrayList<>();    //it is good practice to pass list as parameter, rather than declaring it as global
        postorderTraversal(curr, postorder);      //as postorder is a dfs traversal technique, so it traverse recursively, and when curr becomes null, we just return(backtrack), that's why we make separate postorder traversal method for performing postorder traversal
        return postorder;           // List is an object (non-primitive), so when passed to a method, a copy of its reference is passed,  so modifications (add/remove) affect the same list. Changes persist across recursive calls until the list is explicitly cleared or reset (as in backtracking)
    }

    //helper method for recursive postorder traversal, with void return type, for backtracking on encountering 'null', without doing anything extra
    public static void postorderTraversal(TreeNode1 curr, List<Integer> postorder)
    {
        //base case
        if(curr == null)
        {
            return;
        }

        //recursive cases
        postorderTraversal(curr.left, postorder);
        postorderTraversal(curr.right, postorder);
        postorder.add(curr.val);
    }


    //method to return list of lists, where each list contains all nodes of a level (from level 0/1 to last level)
    public static List<List<Integer>> doLevelOrderLevelWise(TreeNode1 root) {
        List<List<Integer>> levelOrderLevelWise = new ArrayList<>();        //list of lists to store the lists, and return
        Queue<TreeNode1> q = new LinkedList<>();        //Queue for BFS traversal
        if(root != null) q.offer(root);      //SEEDING

        while (!q.isEmpty())
        {
            //If we have to store all the nodes of a level into list, then we don't do like normal BFS traversal logic inside while.
            //The only new thing is, for each while loop traversal, we calculate it's size (which stores the number of nodes at that level) and make a list to store the nodes of current level, and we run a for loop till that size,
            // so that we can poll all those nodes of same level and rest thing we do same as normal BFS, i.e., after polling front of Queue, add it to list, and check for left and right child node of polled node, if they are not null, offer them to Queue.
            int n = q.size();
            List<Integer> currLevel = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                TreeNode1 curr = q.poll();
                currLevel.add(curr.val);

                if (curr.left != null) q.offer(curr.left);
                if (curr.right != null) q.offer(curr.right);
            }

            levelOrderLevelWise.add(currLevel);
        }
        return levelOrderLevelWise;
    }
}

//user-defined type to store the nodes of the tree.
class TreeNode1
{
    int val;
    TreeNode1 left, right;
    public TreeNode1(int val)
    {
        this.val = val;
        this.left = null;
        this.right = null;
    }
}


/*
--- Overall Time and Space Complexities for All Traversals ---

1. BFS / Level-Order Traversal:
   Time Complexity: O(n)
     -> Each node is enqueued and dequeued exactly once, so total work is linear in n.
   Space Complexity: O(w + n) → O(n)
     -> The queue can hold up to w nodes (maximum width, worst-case O(n)),
        and the result list stores all n values.

2. Level-Order Level-Wise Traversal:
   Time Complexity: O(n)
     -> Same as BFS: every node is visited and processed once.
   Space Complexity: O(w + n) → O(n)
     -> Same as BFS: O(w) for the queue at maximum width,
        plus O(n) to store all levels in the final output.

3. Preorder Traversal (DFS):
   Time Complexity: O(n)
     -> Every node is visited exactly once while traversing in root-left-right order.
   Space Complexity: O(h + n) → O(n)
     -> O(h) for the recursion stack where h is tree height (logn for balanced trees, n for skewed),
        plus O(n) for the list storing all node values.

4. Inorder Traversal (DFS):
   Time Complexity: O(n)
     -> Every node is visited once in left-root-right order.
   Space Complexity: O(h + n) → O(n)
     -> Same reasoning as preorder: recursion stack depth is h,
        and storing the traversal result takes O(n).

5. Postorder Traversal (DFS):
   Time Complexity: O(n)
     -> Every node is visited once in left-right-root order.
   Space Complexity: O(h + n) → O(n)
     -> Same reasoning as preorder and inorder:
        O(h) recursion stack space plus O(n) for the traversal result.

Notes:
- h = height of the tree (logn for balanced trees, n for skewed trees).
- w = maximum width of the tree (≤ n).
- Auxiliary space (excluding output storage) is O(w) for BFS and O(h) for DFS.
- Including output storage, all traversals simplify to O(n) space in the worst case.
*/








/*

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

*/
