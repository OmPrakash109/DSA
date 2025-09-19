package Graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Dijkstras_Algorithm
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        ArrayList<ArrayList<Edge3>> graph = new ArrayList<>();  //making an Adjacency List implementation of graph

        int v = sc.nextInt();   //number of vertices
        int e = sc.nextInt();   //number of edges

        for(int i = 0; i < v; i++)      //allocating memory space to the inner ArrayLists
        {
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i < e; i++)  //input the edges
        {
            int s = sc.nextInt();
            int d = sc.nextInt();
            int w = sc.nextInt();

            graph.get(s).add(new Edge3(s,d,w));     //adding each edge at 's' vertex's index of the 'graph'
        }

        int src = sc.nextInt();     //input the 'src' calculate the distances/cost from.

        int[] cost = dijkstra(graph, v, src);   //call the dijkstra's algorithm logic method with arguments as 'graph' for traversal, number of vertices 'v' for setting the size of 'cost[]' and visited array 'vis[]' & the source vertex for the dijkstra's algo
        //store the result of dijkstra method into a cost[] array which holds the shortest path/minimum cost to travel from 'src' vertex to all other vertices including 'src'
        for(int i : cost)   //print the min costs/distances
        {
            System.out.print(i + " ");
        }
    }

    public static int[] dijkstra(ArrayList<ArrayList<Edge3>> graph, int v, int k)
    {
        PriorityQueue<Edge3> pq = new PriorityQueue<>();   //1. Using PriorityQueue so that we get neighbour with minimum distance as it stores the edges according to minimum weight on top
        int[] cost = new int[v];    //2. cost array to store the final cost/distance of reaching from source vertex 'k' to all other vertices including src.
        boolean[] vis = new boolean[v];     //visited array to keep track if a vertex has been visited or not by marking it true if it comes and is not visited.

//        for(int i = 0; i < v; i++)
//        {
//            cost[i] = Integer.MAX_VALUE;
//        }
        Arrays.fill(cost, Integer.MAX_VALUE);   //first filling the cost array with Infinity or Max value assuming they are far apart and we are putting stress on every vertex which we'll relax one by one.
        cost[k] = 0;        //cost/distance/time of going from src vertex to src vertex is always 0.

        pq.offer(new Edge3(k,k,0));     //seeding the PriorityQueue with edge as soon as we get new cost, with same src and des as src, with weight 0 (it is typically done before the RMW ops of Queue/PriorityQueue)
        while(!pq.isEmpty())    //do RMW until the PriorityQueue becomes empty, mean until all the vertices are marked as visited and minimum distance found from src to each vertex.
        {
            Edge3 E = pq.poll();    //Remove/poll the top of the PriorityQueue which holds the edge with minimum weight

            if(vis[E.d]) continue;      //if the destination vertex of current edge is already visited means minimum distance/cost for the vertex has been found so skip the iteration for it.
            vis[E.d] = true;    //if not then Mark as visited

            for(int i = 0; i < graph.get(E.d).size(); i++)  //Now check all the neighbour vertices through it's respective neighbour Edge, of the just visited vertex, and push em to pq.
            {
                //E has already been relaxed, so now we'll relax the neighbouring vertices of E.
                Edge3 neighbourEdge = graph.get(E.d).get(i);    //store each edge one by one.
                //🔄In Dijkstra’s algorithm, We relax an edge, which may lead to updating the cost of a neighboring vertex.
                if(E.w + neighbourEdge.w < cost[neighbourEdge.d])   //check whether weight of current edge (which is technically the src vertex weight so far) + weight of its current neighbour edge is less than the weight/cost of neighbour edge's des vertex which is the neighbour vertex with potential minimum weight.
                {
                    cost[neighbourEdge.d] = E.w + neighbourEdge.w;  //if above condition is true, then update the cost array's neighbour edge des vertex (which is also the index of the des vertex) with the smaller cost/distance.
                    pq.offer(new Edge3(E.d, neighbourEdge.d, cost[neighbourEdge.d]));   //After relaxation, push the neighbour edge with updated cost to pq.
                }
            }
        }
        return cost;    //finally return cost array which is final output of dijkstra's algorithm.
    }
}

//make an Edge class to store the src,dest,weight as a single component for each edge of the graph.
class Edge3 implements Comparable<Edge3>    //Edge class implements Comparable<Edge> to override the 'compareTo(Edge that)' method of PriorityQueue so that edge with minimum edge weight is given the highest priority and appears at top of the pq so can be polled first;
{
    int s,d,w;
    Edge3(int s, int d, int w)
    {
        this.s = s;
        this.d = d;
        this.w = w;
    }

    public int compareTo(Edge3 that)    //overriding the 'compareTo()' method of PriorityQueue class as our pq stores values of user-defined data type 'Edge' so set any subcomponent of the 'Edge' of the pq as priority (like here we are setting 'w' as the priority),
    {                                   //we override the compareTo Method with argument of same user-defined data type (Edge here), and then do
        return this.w - that.w;         //return this.w - that.w   which means sort the edges in pq on the basic of minimum weight on top as it is min-heap.
    }
}

