package TUF.Graphs.BFS_DFS;

/*
Using DFS ---
- Same logic as of BFS for detecting cycle in undirected graph
- Only difference is that in BFS, as whole BFS logic is in 1 method, so when we got visited nbr that was not parent, we returned true and this true was returned by whole BFS method and over.
- But in DFS, we do recursion which calls method inside method so if a method returns true, it's calling method must also return true (to pass the outcome up to the recursion chain), so for this,
        inside condition where
        we check !vis[nbr], instead of just writing dfs(), we check (if dfs() == true), we return true

 - else at last we return false, means no where we got cycle in the graph
*/

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CycleDetection_UG_DFS
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        List<List<Integer>> graph = new ArrayList<>();

        for(int i = 0; i <= n; i++)     //we are making 1-based graph (so included n)
        {
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i < m; i++)
        {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            graph.get(src).add(dest);
            graph.get(dest).add(src);
        }

        boolean isCyclePresent = isCycle(n, graph);
        System.out.println(isCyclePresent);
    }

    public static boolean isCycle(int V, List<List<Integer>> graph)
    {
        boolean[] vis = new boolean[V+1];       //since 1-based graph so V+1 size

        //if there is cycle in any component of graph, so graph has cycle, so checking for cycle in all components
        for(int i = 1; i <= V; i++)     //since 1-based graph so 1 to V(included)
        {
            if(!vis[i])
            {
                if(detectCycle(i, -1, graph, vis)) return true;     //we don't just call detectCycle() (which is main DFS method call), but also returns its value
            }
        }
        return false;
    }

    //main DFS login in detectCycle() method
    public static boolean detectCycle(int startNode, int parentNode, List<List<Integer>> graph, boolean[] vis)
    {
        vis[startNode] = true;      //first things in any DFS call, to mark dfs calling node as visited (like first things in temple to ring the temple bell)

        //traversing the neighbours of current startNode
        for(int nbr : graph.get(startNode))
        {
            if(!vis[nbr])
            {
                if(detectCycle(nbr, startNode, graph, vis))         //KEY DIFFERENCE from BFS - as DFS is recursive algo, so for each nbr call, we must return its outcome
                {                                                        //current startNode is parent for its neighbours, as any node is parent for its neighbours
                    return true;
                }
            }
            else if(nbr != parentNode)       //main logic for cycle detection, same as BFS
            {
                return true;
            }
        }
        return false;
    }
}


/*
TC - O(N + 2E) as for every node we visit all degrees/adjacent nodes and summation of all adjacent nodes is 2E
SC - O(N) ( O(N) recursion stack space in worst case assuming all nodes are connected + O(N) visited array)
*/