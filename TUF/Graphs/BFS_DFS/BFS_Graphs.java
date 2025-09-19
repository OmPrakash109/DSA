package TUF.Graphs.BFS_DFS;

/*
KEY NOTE - WHEN WE MARK NODE AS VISITED:
In BFS - when we are traversing the neighbours of the removed node, and IF A NEIGHBOUR IS UNVISITED, WE MARK IT VISITED and add it to Queue.
In DFS - when we traverse the neighbours of the node passed in dfs call, and whenever we make a dfs recursion call with a node, WE FIRST MARK THE NODE WITH WHICH DFS RECURSION CALL IS MADE, AS VISITED

KEY NOTE - WEN WE PRINT/ADD NODE IN LIST
In BFS - JUST AFTER REMOVING THE NODE FROM THE QUEUE, WE PRINT/ADD THE NODE INTO LIST
In DFS - JUST AFTER MARKING THE NODE AS VISITED, WE PRINT/ADD THE NODE INTO LIST

- Also In DFS, whenever we pass dfs_list in dfs recursion call, the updated dfs_list is passed as List is a non-primitive data type so it is pass-by-reference)
*/

//BFS traversal of graph considering the edges of the graph has no weights.
//It works for both directed and undirected graph.
//Small tweaks for 0-based graphs and 1-based graphs.
//In graphs, when we say index, it means same as node/vertex as node/vertex are represented by index of adjacency list.

/*
In BFS (Breadth First Search) traversal (also called Level order traversal):
- any node can be starting node (unlike tree where we had root as starting node)
- then we move from the starting node to all neighboring nodes that are at an equivalent distance (level 1 nodes) and then from there to their eqv distance nodes .... till all nodes are visited.
- there will be only 1 node at level 0, which is our starting node.
- BFS is implemented using Queue (FIFO) as in BFS we move Breadth wise.

Initial Configuration of BFS in Graph—
1. Declare a Queue (FIFO) and add(offer) the starting node into it.
2. Declare a visited array (of size n if the graph is 0-based, of size n+1 if the graph is 1-based), and mark the starting node index as 1 (visited) (as starting node is traversed when we added it into Queue)
3. keep removing the elements from the queue and print them/add to list until the queue becomes empty.
4. For step 3 to get completed, after removing each element from Queue, explore/traverse to it's neighbours and if a neighbour is not visited, mark is visited and add (offer) is to the Queue.
5. keep doing step 3 until the queue becomes empty.


*/

import java.util.*;

public class BFS_Graphs
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();   //number of nodes/vertices
        int m = sc.nextInt();   //number of edges

        List<List<Integer>> graph = new ArrayList<>();      //graph (adjacency list representation)
        //if graph is 0-based
        for(int i = 0; i < n; i++)                  //as 0-based graph, so not including n, as we need nodes numbered till n-1
        {
            graph.add(new ArrayList<>());           //as ArrayList has 'null' values as default so first initialize the ArrayLists for each node.
        }

//        //KEY DIFFERENCE from 0-based graph - if graph is 1-based - so we need n+1 indices as to if there are 5 nodes and to store 5th node, we need 5th index
//        for(int i = 0; i <= n; i++)     //In 1-based graph, we need 1 extra list (so we fill list from 0 to n (inclusive))
//        {
//            graph.add(new ArrayList<>());
//        }

        for(int i = 0; i < m; i++)      //taking input the edges and adding the neighboring nodes of each node
        {
            int u = sc.nextInt();
            int v = sc.nextInt();

            graph.get(u).add(v);
            graph.get(v).add(u);        //if graph is directed, then no need of this
        }

//        int startIndex = sc.nextInt();  //WHEN STARTING NODE IS GIVEN     -- startIndex == startNode as In graph, each node is represented is index of adjacency list
//        List<Integer> bfsTraversal = bfsOfGraph(n, graph, startIndex);      //WHEN STARTING NODE IS GIVEN

        List<Integer> bfsTraversal = bfsOfGraph(n, graph);      //calling method to return list of nodes in bfs order
        System.out.println(bfsTraversal);
    }


    //BFS logic (level-order logic) - if the graph is 0-based --------------------
    public static List<Integer> bfsOfGraph(int V, List<List<Integer>> graph)        //or public static List<Integer> bfsOfGraph(int V, List<List<Integer>> graph, int startIndex) - WHEN STARTING NODE IS GIVEN
    {
        List<Integer> bfs = new ArrayList<>();      //list to store the nodes in bfs order

        boolean[] vis = new boolean[V];     //IMPORTANT - visited array to keep track of visited nodes - used in all Traversal algorithms
        Queue<Integer> q = new LinkedList<>();      //Queue is used for BFS implementation

        q.offer(0);  // SEEDING - if starting node is not given, assume 1st vertex (if 1-based graph) or 0th vertex (if 0-based graph) to be starting vertex.
        vis[0] = true;      //after pushing staring node in queue, mark it as visited so that it is not visited again
//        q.offer(startIndex)         //WHEN STARTING NODE IS GIVEN
//        vis[startIndex] = true;     //WHEN STARTING NODE IS GIVEN

        while(!q.isEmpty())     //keep removing elements of queue until is become empty
        {
            int node = q.poll();    //removed the element at the front of the Queue
            bfs.add(node);      //add it to list


            //Main BFS logic - explore the neighbours the current node and if a neighbour node is not visited, mark is visited and push it to the Queue
            for(int nbr : graph.get(node))
            {
                if(!vis[nbr])
                {
                    vis[nbr] = true;
                    q.offer(nbr);
                }
            }
        }

        return bfs;
    }

//    //BFS traversal - if the graph is 1 -based ------------------
//    public static List<Integer> bfsOfGraph(int V, List<List<Integer>> graph)      //or public static List<Integer> bfsOfGraph(int V, List<List<Integer>> graph, int startIndex) - WHEN STARTING NODE IS GIVEN
//    {
//        List<Integer> bfs = new ArrayList<>();
//
//        boolean[] vis = new boolean[V + 1];     //KEY DIFFERENCE FROM 0-based graph - as it is 1-based graph, so visited array size would be (number of nodes + 1).
//        Queue<Integer> q = new LinkedList<>();
//
//        q.offer(1);     //KEY DIFFERENCE from 0-based - considering first node which is 1 as the starting index is no starting node is given
//        vis[1] = true;  //KEY DIFFERENCE from 0-based - marking the first node as visited
////        q.offer(startIndex)         // seeding - WHEN STARTING NODE IS GIVEN
////        vis[startIndex] = true;     //WHEN STARTING NODE IS GIVEN
//
//        while(!q.isEmpty())
//        {
//            int node = q.poll();
//            bfs.add(node);
//
//            for(int nbr : graph.get(node))
//            {
//                if(!vis[nbr])
//                {
//                    vis[nbr] = true;
//                    q.offer(nbr);
//                }
//            }
//        }
//        return bfs;
//    }

}




