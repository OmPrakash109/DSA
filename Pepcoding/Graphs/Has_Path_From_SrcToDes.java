package Pepcoding.Graphs;


import java.util.Scanner;
import java.util.ArrayList;

public class Has_Path_From_SrcToDes
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int v = sc.nextInt();   //number of vertices
        int e = sc.nextInt();   //number of edges

        ArrayList<Edge>[] graph = new ArrayList[v];     //graph as Adjacency list
        for(int i = 0; i < v; i++)
        {
            graph[i] = new ArrayList<>();   //filling graph with empty ArrayLists as initially they are null
        }

        //adding the edges
        for(int i = 0; i < e; i++)
        {
            int src = sc.nextInt();
            int dest = sc.nextInt();

            graph[src].add(new Edge(src, dest));
            graph[dest].add(new Edge(dest, src));
        }

        int s = sc.nextInt();
        int d = sc.nextInt();

        boolean[] vis = new boolean[v];     //boolean array to keep track of visited vertices

        boolean res = hasPath(graph, s, d, vis);
        System.out.println(res);
    }

    public static boolean hasPath(ArrayList<Edge>[] graph, int src, int dest, boolean[] vis)
    {
        //base case
        if(src == dest) return true;

        vis[src] = true;    //marking src as visited
        for(Edge e : graph[src])    //exploring neighbours or checking if there is path to dest from curr vertex's neighbour, as if we can go to dest from my neighbour, means i can also go dest from my vertex
        {
            if(vis[e.nbr] == false)     //checking from neighbour only if it's not visited
            {
                boolean hasNbrPath = hasPath(graph, e.nbr, dest, vis);      //if can go to dest from neighbour
                if(hasNbrPath) return true;                                 //so can go to dest from the vertex also whose neighbour is leading to dest
            }
        }
        return false;    //returning false if can't reach dest from curr src vertex
    }
}

class Edge
{
    int src, nbr;
    Edge(int src, int nbr)
    {
        this.src = src;
        this.nbr = nbr;
    }
}
