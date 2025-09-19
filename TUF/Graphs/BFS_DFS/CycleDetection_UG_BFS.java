package TUF.Graphs.BFS_DFS;

/*
Using BFS -
if we visited a neighbour node that is already visited but it is not the parent of current node, that means it has already been touched by some other node, so there is a cycle.

We write code considering multiple components so that it detects cycle for both connected graph as well as disconnected graph--
- we say a graph have a cycle, if any of its components have a cycle.
*/

import java.util.*;

public class CycleDetection_UG_BFS
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i < n; i++)      //sincle 0-based graph, so 'n' not included
        {
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i < m; i++)
        {
            int src = sc.nextInt();
            int dest = sc.nextInt();

            graph.get(src).add(dest);
            graph.get(dest).add(src);       //since undirected graph
        }

        boolean isCyclePresent = isCycle(n, graph);
        System.out.println(isCyclePresent);
    }

    public static boolean isCycle(int V, List<List<Integer>> graph)
    {
        boolean[] vis = new boolean[V];     //since 0-based so V else for 1-based, we use V+1 size

        for(int i = 0; i < V; i++)      //we are calling detectCycle BFS login from each node as there might be disconnected graph and is any if its component have cycle then whole graph will have cycle
        {                               //and since 0-based graph so loop from 0 to V-1
            if(!vis[i])
            {
                if(detectCycle(i, graph, vis))
                {
                    return true;
                }
            }
        }
        return false;
    }

    //main BFS logic in detectCycle() method
    public static boolean detectCycle(int startNode, List<List<Integer>> graph, boolean[] vis)
    {
        Queue<Pair> q = new LinkedList<>();     //we store value of type 'Pair' as we will be storing two values in Queue 'current Node' and 'parent Node', as for detecting cycle we must have the knowledge of parent node of current node

        q.offer(new Pair(startNode, -1));       //ALWAYS remember to pass user-defined type using 'new' keyword
        vis[startNode] = true;

        while(!q.isEmpty())
        {
            Pair pair = q.poll();
            int currNode = pair.first;
            int parentNode = pair.second;

            //traversing the neighbours the currentNode
            for(int nbr : graph.get(currNode))
            {
                if(!vis[nbr])
                {
                    vis[nbr] = true;
                    q.offer(new Pair(nbr, currNode));       //as for neighbour of current node, current node is parent of neighbour node
                }
                else if(nbr != parentNode)      //IMPORTANT - this is main logic line of cycle detection in undirected graph using BFS
                {                               //If the neighbour of current node is already visited but it is not its parent, then it must be visited by some other node so there is cycle in graph
                    return true;
                }
            }
        }
        return false;       //if cycle not detected, return false
    }
}

class Pair
{
    int first, second;
    public Pair(int first, int second)
    {
        this.first = first;
        this.second = second;
    }
}



/*
Summation(adjacent_nodes = summation(degrees) = 2E (for undirected graph), E for directed graph;
TC - O(N + 2E) - normal BFS time complexity - as for every node (N) we are traversing all it's adjacent node and summation of adjacent nodes = summation of degrees = 2E for undirected graph (for directed it is E)
it can be said that there is for loop and for every iteration it calls, but the things is for each iteration it doesn't traverse N nodes,
so we can say it is O(N + 2E) + O(N) which is essentially O(N + 2E)

SC - O(N) (as queue stores N nodes) + O(N) (for vis array) = O(N)
*/