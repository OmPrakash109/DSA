package TUF.Graphs.Topological_Sort;

/*

Solved using Kahn's Algorithm logic or Topological Sort using BFS which is applied on DAG(Directed Acyclic Graph).
If we are able to Generate Topo Sort, that means there is no cycle and if we are not able to generate Topo Sort, that means there is cycle in the graph.

As we know Topological sort is not possible on Cyclic graph, but we'll still try to apply it on it for cycle detection using BFS.
If the Topo Sort comes out to be exactly having N or V elements, then we can say it is DAG,
But if Topo Sort has anything lesser than N or V elements then that means there is Cycle in the graph.
This would happened as, due to presence of cycle, the indegree of nbr won't become 0 and hence won't be pushed to Queue, and becomes empty early on without accumulating every node. So Topo sort not possible in graphs with cycle.

pre-hint-for-qs-[WHENEVER THERE IS QUESTION INVOLVING CYCLE DETECTION IN DIRECTED GRAPH, APPLY CYCLE DETECTION IN UNDIRECTED GRAPH USING BFS WHICH USES TOPOLOGICAL SORT USING BFS/KAHN'S ALGORITHM,  as it doesn't only detects cycle but also gives topological order of vertices.]
*/

import org.w3c.dom.Node;

import java.util.*;

public class CycleDetection_DG_BFS_KahnsAlgo
{
    public static void main(String[] args) {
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

            graph.get(u).add(v);        //as Kahn's Algo, so undirected graph, so just from u -> v
        }

        boolean cycle = isCyclePresent(graph);
        System.out.println(cycle);
    }

    public static boolean isCyclePresent(List<List<Integer>> graph)
    {
        int V = graph.size();
        Queue<Integer> q = new LinkedList<>();

        //filling indegree array
        int[] indegree = new int[V];
        for(int i = 0; i < V; i++)
        {
            for(int nbr : graph.get(i))
            {
                indegree[nbr]++;
            }
        }

        //SEEDING
        for(int i = 0; i < V; i++)
        {
            if(indegree[i] == 0)
            {
                q.offer(i);
            }
        }

        List<Integer> topoSort = new ArrayList<>();     //can also use Array instead of List, as in qs like Course Schedule II, where we use Kahn's algorithm/cycle detection in undirected graph using bfs, the array's index 'i' would help in getting the number of nodes/elements in topoSort array, that we use there to check if i == V, then toposort possible, means graph is DAG, so NO CYCLE, return false;
        while(!q.isEmpty())
        {
            int node = q.poll();
            topoSort.add(node);

            //traversing the nbrs
            for(int nbr : graph.get(node))
            {
                //poll front of Queue, and as it is Topological Sort using BFS/Kahn's algorithm, so popped node means it had indegree 0, and after popping it is becoming part of the topo sort order, so conceptually it is removed along with its outgoing edges from the graph, so its nbrs' indegree will reduce by 1
                if(indegree[nbr] == 0)
                {
                    q.offer(nbr);
                }
            }
        }

        //Main logic of Cycle detection in Directed graph using BFS, through Kahn's Algo.
        if(topoSort.size() == V) return false;      //if topoSort list contains all the vertices, means the graph was DAG, so no cycle
        return true;               //if topoSort list couldn't get all the vertices, means there is cycle.
    }
}

//we can just keep counter variable, in place of storing topoSort in array as we are concerned with number of times elements gets popped from Queue, which also tells number of elements in topoSort array.


//TC - O(V+E)
//SC = O(2N)