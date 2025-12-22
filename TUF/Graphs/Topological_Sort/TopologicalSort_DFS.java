package TUF.Graphs.Topological_Sort;

/*
Topological Sort:
- linear ordering of vertices such that if there is an edge from u to v, u appears before v in that ordering.
- only valid on DAG (Directed Acyclic Graph)
        - not on undirected as if it is undirected then the condition of 'u appears before v' can't be satisfied.
        - not on cyclic as if it is cycle then also the condition of 'u appears before v' can't be satisfied.

Topological Sort using DFS ----------------

- Everything same as normal DFS(considering multiple components), just we use a Stack to get the ordering (Stack stores the topo order in reverse), and at end of dfs() method (last line), we add the current node to Stack, before leaving current dfs call.
- Adding at last of dfs() means, when we go out of current dfs() call, control goes to dfs call of it's parent node, so essentially we are backtracking.
- So before backtracking(going back from current node to its calling node), we add the current node to Stack, in that way it gets stored in Reverse topological order.
- Once all nodes are visited, we transfer all the vertices from Stack to an int Array and return it. (It gets stored in correct topo order as stack stores data in LIFO way).

e.g.
vertices:
5 -> 0
4 -> 0
5 -> 2
2 -> 3
3 -> 1
4 -> 1

possible topo sort:
5 4 2 3 1 0
or
4 5 2 3 1 0

If 1-based graph:
Input:
6 6
6 1
5 1
6 3
3 4
4 2
5 2
Output:
[6, 5, 3, 4, 2, 1]

Topological Sort order is different for DFS implementation and BFS implementation(Kahn's algo) Because DFS depends on the recursion path and adjacency traversal order,
while BFS (Kahn’s Algorithm) processes nodes based on current indegree-0 vertices in queue order—so different processing sequences naturally yield different but valid topological orders.

TC - O(N+E) or O(V+E)  - normal time complexity of DFS for directed graph
SC - O(N) + O(N) = O(N)
*/

import java.util.*;

public class TopologicalSort_DFS
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        List<List<Integer>> graph = new ArrayList<>();
        int n = sc.nextInt();
        int m = sc.nextInt();

        for(int i = 0; i <= n; i++)     //KEY DIFFERENCE FROM 0-based
        {
            graph.add(new ArrayList<>());       //considering 1-based graph, so included n
        }

        for(int i = 0; i < m; i++)      //Whether 0-based or 1-based, edges number will be same = m
        {
            int u = sc.nextInt();
            int v = sc.nextInt();

            graph.get(u).add(v);        //since it is directed graph, so we add edge only one way
        }

        int[] topoSort = getTopologicalSortUsingDFS(graph);
        System.out.println(Arrays.toString(topoSort));
    }

    public static int[] getTopologicalSortUsingDFS(List<List<Integer>> graph)
    {
        int graphSize = graph.size();       //AS IT IS 1-BASED GRAPH, AND WE ARE NOT GIVEN NUMBER OF VERTICES IN PARAMETER, SO THIS SIZE OF GRAPH MEANS 1 MORE THAN NUMBER OF VERTICES;
        int V = graphSize - 1;              //number of vertices is 1 less than graph size for 1-based graph

        boolean[] vis = new boolean[V+1];       ////KEY DIFFERENCE FROM 0-based - since it is 1-based graph, so size = V+1
        Stack<Integer> st = new Stack<>();      //stack to store the topo sort order (stores in rev order that we get in correct order and store in array later)

        //applying dfs in all components to get complete topo sort
        for(int i = 1; i <= V; i++)      ////KEY DIFFERENCE FROM 0-based - since it is 1-based graph, so we apply dfs from vertex 1 to vertex V (last vertex)
        {
            if(!vis[i])
            {
                dfs(i, graph, vis, st);
            }
        }

        int[] topoSortOrder = new int[V];     //array to store node in topo sort order, size will be same as number of vertices
        int i = 0;
        while(!st.isEmpty())            //popping elements from top and storing in array, hence elements are getting stored in correct order
        {
            topoSortOrder[i++] =  st.pop();
        }

        return topoSortOrder;
    }

    //dfs logic
    public static void dfs(int node, List<List<Integer>> graph, boolean[] vis, Stack<Integer> st)
    {
        vis[node] = true;       //first thing in dfs

        //traversing the neighbours
        for(int nbr : graph.get(node))
        {
            if(!vis[nbr])
            {
                dfs(nbr, graph, vis, st);
            }
        }

        st.push(node);      // MAIN LOGIC FOR TOPOLOGICAL SORT - adding node in stack just before backtracking, store in rev topo sort order
    }
}
