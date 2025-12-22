package TUF.Graphs.BFS_DFS;

/*
-------Cycle Detection in Directed Graph--------

The cycle detection logic in Directed graph is different from logic of cycle detection in Undirected Graph.

As in Directed graph, if we get nbr which is already visited and is not parent of current node, that does not mean there is cycle.
IMPORTANT - ON THE SAME PATH, NODE HAS TO BE VISITED AGAIN, THEN ONLY WE CAY SAY, THERE IS CYCLE IN DIRECTED GRAPH.

OR, ** IF, IN any COMPONENT of GRAPH, while TRAVERSING nbr NODES, we Get a nbr NODE that is vis AS WELL AS pathVis, that means there is a cycle.- so we return true - **
       *and everywhere we are making dfs calls, we enclose that in if condition, that if dfs() call returns true, then return true so as to pass true to previous node.*
       *Most imp part - do backtracking for visPath at end of bfs() method, to remove curr node from curr path as control going out of dfs() method means curr node getting out of curr path*

So for this, we take two visited arrays, a visited array 'vis' and a path visited array 'pathVis'.

- First we do like normal DFS call DFS on every node is it not visited (to check for cycle in all components).
- Then in each DFS call, we first mark node as visited as well as pathVisited saying the node is currently in the same path.
- Then we traverse the nbrs and call dfs from them is they are not visited and if they are visited then we check:
        - if they are path visited, if true that means there is a cycle so we return true.
- IMPORTANT THING - at last of dfs method, we unmark the pathVis for current node, as if we're going out of dfs method for current node,
   that means we are backtracking to previous/parent/calling node, so this node will no longer be in the same path, so we mark them as false before leaving dfs method.
|________________________________________________________________________________________________________________________________________________________________________________________________|
| In traversals in trees and graphs, When we go to the previous node, like we reached a node and there is no node further to traverse so it traverse back to the previous node,                  |
| This actually means in code,                                                                                                                                                                   |
| the control has come out of that method called by child node and it has gone to the line where this method was called and that line lies inside the method which was called by the parent node,|
| so essentially traversing back to the parent note or calling node means going back to the method where that child note was called.                                                             |
|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|

pre-hint-for-qs-[WHENEVER THERE IS QUESTION INVOLVING CYCLE DETECTION IN DIRECTED GRAPH, APPLY CYCLE DETECTION IN UNDIRECTED GRAPH USING BFS WHICH USES TOPOLOGICAL SORT USING BFS/KAHN'S ALGORITHM,  as it doesn't only detects cycle but also gives topological order of vertices.]
*/

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CycleDetection_DG_DFS
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i < n; i++)      //as 0-based graph, so n not included
        {
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i < m; i++)
        {
            int u = sc.nextInt();
            int v = sc.nextInt();

            graph.get(u).add(v);        //as directed graph so we don't do graph.get(v).add(u)
        }

        boolean cycle = isCyclePresent(graph);
        System.out.println(cycle);
    }

    public static boolean isCyclePresent(List<List<Integer>> graph)
    {
        int V = graph.size();

        boolean[] vis = new boolean[V];     //boolean visited array to keep track of, if a node is visited or not - size = V as 0-based (for 1-based, size = V+1)
        boolean[] pathVis = new boolean[V]; //boolean pathVisited array to check if a node is visited again in the same path or not, if it is vis i.e. vis[nbr] is true and lies in same path, i.e. pathVis[nbr] also true, then there is a cycle

        //As graph can have multiple components, co we check for cycle in all components
        // if there is cycle in any component of graph, that means graph contains cycle, so returns true then and there.
        for(int i = 0; i < V; i++)
        {
            if(!vis[i])
            {
                if(dfs(i, graph, vis, pathVis) == true) return true;
            }
        }
        return false;       //if none component return true, means none component have cycle, so return false at last.
    }

    //dfs logic
    public static boolean dfs(int node, List<List<Integer>> graph, boolean[] vis, boolean[] pathVis)
    {
        vis[node] = true;       //first things in bfs
        pathVis[node] = true;       //mark pathVis also true, in cycle detection in directed graph through dfs

        //traverse the neighbours
        for(int nbr : graph.get(node))
        {
            if(!vis[nbr])
            {
                if(dfs(nbr, graph, vis, pathVis)) return true;      //if any dfs() call returns true, the calling node also returns true, to pass true to its calling node
            }
            else if(pathVis[nbr])       //VVI - if a nbr node is already visited and lies in the same path, means it is getting visited again in same path, so there is cycle
            {
                return true;
            }
        }

        pathVis[node] = false;          //MOST IMPORTANT - on going out of current dfs call, unmark pathVis for current node, as going out of curr dfs call means, control goes to this node's dfs() calling node dfs() call, means backtracking
        return false;       //if there is no cycle in current component, we return false;
    }
}

/*
TC - O(N+E) - as directed graph, so each edge is visited only 1 time so just E, and in undirected graph, as each edge is visited 2 times, so O(N+2E)
SC - O(N) + O(N) = O(N)
*/

/*
Sample test case -

*/