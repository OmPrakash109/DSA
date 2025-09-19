package Graph;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Bellman_Ford_Algorithm
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int v = sc.nextInt();   //input number of vertices, it tells us what size to keep for 'res' array
        int e = sc.nextInt();   //input number of edges, it tells us how many times we use run for loop to get that many edges

        ArrayList<Edge4> graph = new ArrayList<>();  //made an Edge list as in Bellman-Ford, we just have to store all the edges (which has src, dest, edge weight) and iterate through it in the input order one by one during relaxation

        for(int i = 0; i < e; i++)
        {
            int s = sc.nextInt();   //input src for current edge
            int d = sc.nextInt();   //input dest for current edge
            int w = sc.nextInt();   //input current edge weight

            graph.add(new Edge4(s,d,w)); //add the current edge to the graph (which is implemented as edge list)
        }

        int src = sc.nextInt(); //Take src vertex to start from, once the graph (edge list graph) has been built

        int[] res = bellmanFord(v, graph, src); //call 'bellmanFord' method with arguments as number of vertices which will help me putting size of 'd'/'res' array, the graph to relax and 'src' to start put its travel cost to 0 and as it'll return the 'res' array so string in array

        for(int i = 0; i < v; i++)  //printing the resultant array which contains the cost/time to travel from 'src' vertex to each of the vertices including 'src', so running the loop till 'v' times
        {
            System.out.print(res[i] + " ");
        }
    }

    public static int[] bellmanFord(int v, ArrayList<Edge4> graph, int s)
    {
        int[] d = new int[v];   //first of all making the resultant array, d[], can also name as res[], which is gonna store the min cost/time

//        for(int i = 0; i < v; i++)
//        {
//            d[i] = Integer.MAX_VALUE;
//        }
        Arrays.fill(d, Integer.MAX_VALUE);  //then first filling all the values of resultant array with infinity assuming max time so reach each vertex
        d[s] = 0;   //then filling 's' index value in resultant array as 0 as no cost/time in travelling from src to src

        //Relaxation v-1 times
        for(int i = 0; i < v-1; i++)
        {
            for(Edge4 edge : graph)  //relaxing the graph's vertices for the current iteration
            {
                if(d[edge.s] != Integer.MAX_VALUE && d[edge.s] + edge.w < d[edge.d])    //the first part of the condition 'Ensure the edge's source has been visited (safe to relax)' avoiding overflows as if d[edge.s] is already Integer.MAX_VALUE and we add edge.w to it, it'll overflow and give -ve or incorrect result
                {                                                                       //the second part of the condition checks 'to See if the new path offers a shorter distance'
                    d[edge.d] = d[edge.s] + edge.w;
                }
            }
        }
        return d;
    }
}

//Make an Edge class to make and store(as it's object) the edges with src, dest and edge weight
class Edge4
{
    int s, d, w;
    Edge4(int s, int d, int w)
    {
        this.s = s;
        this.d = d;
        this.w = w;
    }
}

//Bellman-Ford implementation uses the dynamic programming approach, as it iteratively builds up shortest path solutions using the results from previous iterations stored in d[].

