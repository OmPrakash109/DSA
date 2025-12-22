package TUF.Graphs.Topological_Sort;

/*
Topological Sort:
- linear ordering of vertices such that if there is an edge from u to v, u appears before v in that ordering.
- only valid on DAG (Directed Acyclic Graph)
        - not on undirected as if it is undirected then the condition of 'u appears before v' can't be satisfied.
        - not on cyclic as if it is cycle then also the condition of 'u appears before v' can't be satisfied.

Topological Sort using BFS (Kahn's Algorithm)-----------------
TBKI - Topological-BFS-Kahn's-Indegree

pre-hint-for-qs-[WHENEVER THERE IS QUESTION INVOLVING CYCLE DETECTION IN DIRECTED GRAPH, APPLY CYCLE DETECTION IN UNDIRECTED GRAPH USING BFS WHICH USES TOPOLOGICAL SORT USING BFS/KAHN'S ALGORITHM,  as it doesn't only detects cycle but also gives topological order of vertices.]

- Slightly modified version of normal BFS   |  Use indegree, which is number of incoming edges to a node.   | Instead of visited array concept and for adding nbr edge to Queue, we don't check if its visited but whether its indegree is 0 or not.
- We use Indegree array - which stores the number of incoming edges to each node node.

- SEEDING - Insert all nodes with indegree 0, into the Queue. (as node is indegree 0, means they have 0 incoming edges, means there is no node before them, so they can appear at the start of the topo sort (if there are multiple nodes with indegree 0, then they can appear in any order at start)).
- Until Queue gets empty, keep popping front of Queue(and that popped element will be in linear ordering (as it had indegree 0, that's why it was offered to Queue at first place)), and add the popped element to a list string topological sort order.
- And traverse the neighbours of the popped node and reduce their indegree by 1, assuming that as the current popped node is already in linear ordering so we are kinda removing it from graph, so the edge from this node to its neighbours will also disappear, so their indegree will reduce by 1.
- KEY DIFFERENCE from normal BFS - while traversing neighbours, we reduce their indegree by 1 and if their indegree == 0 then only we add them into the Queue. (so adding into Queue, doesn't depend on visited array but whether its indegree is 0 or not)

- We can find indegree in the beginning by traversing each node(outer loop) and their nbrs(inner for-each loop) and for each nbr, we increase their indegree by 1.
   This is because, if there is an edge towards neighbours means it is an incoming edge to nbr, so it will count in indegree of that nbr.

e.g. for 0-based graph.
Input:
6 6
5 0
4 0
5 2
2 3
3 1
4 1
Output:
[4, 5, 0, 2, 3, 1]

Topological Sort order is different for DFS implementation and BFS implementation(Kahn's algo) Because DFS depends on the recursion path and adjacency traversal order,
while BFS (Kahn’s Algorithm) processes nodes based on current indegree-0 vertices in queue order—so different processing sequences naturally yield different but valid topological orders.

TC - O(N+E) or O(V+E) - usual BFS time complexity for Directed graph
SC - O(N) + O(N) + (N) = O(N)
*/

import java.util.*;

public class TopologicalSort_BFS_KahnsAlgo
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

            graph.get(u).add(v);        //as directed graph, so just from u -> v
        }

        int[] topoSort = getTopologicalSortUsingBFS(graph);
        System.out.println(Arrays.toString(topoSort));
    }


    public static int[] getTopologicalSortUsingBFS(List<List<Integer>> graph)
    {
        int V = graph.size();       //as it is 0-based graph so size of graph is equal to number of nodes/vertices
        Queue<Integer> q = new LinkedList<>();      //Queue for BFS

        int[] indegreeArr = new int[V];     //indegree array to store the indegree of each node

        //storing indegree of each nbr node by traversing to its parent node
        for(int i = 0; i < V; i++)
        {
            for(int nbr : graph.get(i))
            {
                indegreeArr[nbr]++;
            }
        }

        //SEEDING - for all nodes whose indegree = 0 initially will be at the starting of topo sort order
        for(int i = 0; i < V; i++)
        {
            if(indegreeArr[i] == 0)
            {
                q.offer(i);
            }
        }

        int[] topoSort = new int[V];        //array to store the nodes in topological sort order, as 0-based so size = V, if 1-based then size = V+1
        int i = 0;      //var to maintain indexing of topoSort Array
        while(!q.isEmpty())
        {
            int node = q.poll();

            topoSort[i++] = node;       //after popping current node, we store it in topoSort array as it is in correct linear order on getting popped

            //traversing the nbrs
            for(int nbr : graph.get(node))
            {
                //poll front of Queue, and as it is Topological Sort using BFS/Kahn's algorithm, so popped node means it had indegree 0, and after popping it is becoming part of the topo sort order, so conceptually it is removed along with its outgoing edges from the graph, so its nbrs' indegree will reduce by 1
                indegreeArr[nbr]--;

                if(indegreeArr[nbr] == 0)       //if nbr's indegree becomes 0, means it will also be part in next in topo sort order, so we offer it to Queue.
                {
                    q.offer(nbr);
                }
            }
        }
        return topoSort;
    }
}
