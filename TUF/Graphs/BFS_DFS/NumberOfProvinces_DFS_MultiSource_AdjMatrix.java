package TUF.Graphs.BFS_DFS;

/*
Optimal Appraoch - Graph Traversal (BFS or DFS) - as q talks about connections and as we have to find number of connected components in the adjacency matrix/list graph/provinces in the city.

Number of Provinces = number of connected components in adjacency matrix/adjacency list representation of graph.

- If we use DFS, the number of connected components in graph can be found easily by counting the number of dfs calls from main dfs methods as with each dfs call, it traverses all the nodes connected to the node with the the dfs call has been made (so it counts as 1 whole component/province).
*/

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NumberOfProvinces_DFS_MultiSource_AdjMatrix
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] grid = new int[m][n];
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < n; j++)
            {
                grid[i][j] = sc.nextInt();
            }
        }

        int numOfProvinces = findNumOfConnectedComponents(grid);
        System.out.println(numOfProvinces);
    }

    public static int findNumOfConnectedComponents(int[][] isConnected)
    {
        int V = isConnected.length;

        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i <= V; i++)     //as it is 1-based graph in q, so we initialzed n+1 ArrayLists for including nth node/city as last vertex
        {
            graph.add(new ArrayList<>());

        }
        for(int i = 0; i < isConnected.length; i++)     //converting the adjacency matrix representation of graph to adjacency list representation of graph
        {
            for(int j = 0; j < isConnected[0].length; j++)
            {
                if(isConnected[i][j] == 1 && i != j)      //i != j as in adjacency list we don't put self node in its neighbours list
                {
                    graph.get(i+1).add(j+1);
                    graph.get(j+1).add(i+1);    //as it is undirected graph
                }
            }
        }


        //main dfs logic
        boolean[] vis = new boolean[V+1];      //as it is 1-based graph so V+1, ALSO we don't need dfs_list as we don't need to store the dfs traversal in this question
        //logic for calculating number of provinces in the city/components in the graph - just make initial dfs calls for unvisted nodes and count how many times you made initial dfs calls
        int count = 0;
        for(int i = 1; i <= V; i++)     //we start visited array traversal from 1 as it is 1-based graph
        {
            if(!vis[i])
            {
                count++;
                dfs(i, graph, vis);
            }
        }
        return count;
    }

    //dfs recursion logic
    public static void dfs(int startNode, List<List<Integer>> graph, boolean[] vis)
    {
        vis[startNode] = true;

        for(int nbr : graph.get(startNode))
        {
            if(!vis[nbr])
            {
                dfs(nbr, graph, vis);
            }
        }
    }
}
