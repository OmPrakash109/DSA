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

//DFS traversal of graph considering the edges of the graph has no weights.
//It works for both directed and undirected graph.
//Small tweaks for 0-based graphs and 1-based graphs.
//In graphs, when we say index, it means same as node/vertex as node/vertex are represented by index of adjacency list.


/*
In DFS (Depth First Search) traversal :
- We start from a node and keep moving in depth of the path (through making recursion calls with neighbour) till we reach end of the path (when the node has no more unvisited neighbour or no more neighbour).
(Inside dfs recursion call, we mark the node as visited and print/store in list the node with which we made dfs call.)
- whenever we reach end of any path (means no more unvisited neighbour of that node), the current recursion call ends and control goes back to the recursion calling node, of that node.
- when control goes back to recursion calling node, it tries to visit another unvisited neighbour of that node, and again same things as above happens.
- we do these steps until all nodes are visited marked.

- Implemented using Recursion (which internally uses call Stack)

-- In DFS, What path we will traverse, depends on the adjacency list.
- as for each node, their neighbours are stored in some order, so when we make dfs call with their neighbour, we make the dfs recursion call in their stored order.
- so DFS order may vary depending on adjacency list order (if you add neighbors in a different order).
*/

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DFS_Graphs
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();   //number of vertices
        int m = sc.nextInt();   //number of edges

        List<List<Integer>> graph = new ArrayList<>();      //graph (adjacency list representation)

        //if graph is 0-based
        for(int i = 0; i < n; i++)              //as 0-based graph, so not including n, as we need nodes numbered till n-1
        {
            graph.add(new ArrayList<>());       //initializing lists inside main List (as by default they are null)
        }

//        //KEY DIFFERENCE from 0-based graph - if graph is 1-based
//        for(int i = 0; i <= n; i++)     //as graph is 1-based so we include n so that we have graph with nodes numbered till n
//        {
//            graph.add(new ArrayList<>());
//        }

        for(int i = 0; i < m; i++)
        {
            int u = sc.nextInt();
            int v = sc.nextInt();

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

//        int startNode = sc.nextInt();           //WHEN START NODE IS GIVEN
//        List<Integer> dfsTraversal = dfsOfGraph(n, graph, startNode);     //WHEN START NODE IS GIVEN

        List<Integer> dfsTraversal = dfsOfGraph(n, graph);
        System.out.println(dfsTraversal);
    }

    //method to write main DFS logic - for 0-based graph
    public static List<Integer> dfsOfGraph(int V, List<List<Integer>> graph)        //or public static List<Integer> dfsOfGraph(int V, List<List<Integer>> graph, int startNode) - WHEN START NODE IS GIVEN
    {
        List<Integer> dfs_list = new ArrayList<>();

        boolean[] vis = new boolean[V];     //visited array to keep track of visited nodes

        dfs(0, graph, vis, dfs_list);       //or dfs(startNode, graph, vis, dfs_list) - WHEN START NODE IS GIVEN or else startNode = 0 by default in 0-based graph

        return dfs_list;
    }

//    //method to write DFS logic - for 1-based graph
//    public static List<Integer> dfsOfGraph(int V, List<List<Integer>> graph)         //or public static List<Integer> dfsOfGraph(int V, List<List<Integer>> graph, int startNode) - WHEN START NODE IS GIVEN
//    {
//        List<Integer> dfs_list = new ArrayList<>();
//        boolean[] vis = new boolean[V+1];       //KEY DIFFERENCE from 0-based graph - as graph is 1-based so for keeping track of nth/Vth node, visited array size should be V+1
//        dfs(1, graph, vis, dfs_list);     //KEY DIFFERENCE from 0-based graph - if startNode is not given then by default startNode of 1-based graph is 1, or else dfs(startNode, graph, vis, dfs_list)
//        return dfs_list;
//    }


    //method for dfs recursion logic - easy-peasy - just mark the node with which we made the dfs recursion all, as true and print/add to list the node,
    // and then traverse its neighbouring vertices and if a node is not visited, make recursion call with that node.
    public static void dfs(int startNode, List<List<Integer>> graph, boolean[] vis, List<Integer> dfs_list)
    {
        vis[startNode] = true;      //FIRST THING IN EACH DFS RECURSION CALL, TO MARK NODE AS VISITED
        dfs_list.add(startNode);

        for(int nbr : graph.get(startNode))
        {
            if(!vis[nbr])
            {
                dfs(nbr, graph, vis, dfs_list);
            }
        }
    }

}
