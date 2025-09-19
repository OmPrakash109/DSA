package Graph;

import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Prims_Algorithm
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int v = sc.nextInt();
        int e = sc.nextInt();
        int[][] graph = new int[v][v];

        //In prim's algo, first we fill all the values of 2d array with infinity
        for(int i = 0; i < v; i++)
        {
            for(int j = 0; j < v; j++)
            {
                Arrays.fill(graph[i], Integer.MAX_VALUE);
            }
        }

        for(int i = 0; i < e; i++)
        {
            int s = sc.nextInt();
            int d = sc.nextInt();
            int w = sc.nextInt();

            graph[s][d] = w;
            graph[d][s] = w;
        }
        int cost = prims(graph, v, e);  //storing the return of prims in 'cost' as prims algo returns cost
        System.out.println("Cost of MST: " + cost);
    }
    public static int prims(int[][] graph, int v, int e)
    {
        int sum = 0;    //initializing sum with 0

        //in prims logic we maintain one visited array and one priority queue for extraction
        boolean[] vis = new boolean[v];
        PriorityQueue<Edge1> pq = new PriorityQueue<>();
        pq.add(new Edge1(0,0,0));   //same logic as queue type of qs, like first we have to have something in PriorityQueue that we call poll and do further things, so we added the first value as source - 0, destination - 0, weight - 0

        while(!pq.isEmpty())    //running till the priority queue becomes empty, in this way all neighbours will be visited
        {
            Edge1 temp = pq.poll();  //popping the front element of pq and storing in temp

            if(!vis[temp.d])    //checking if the popped edge's destination is already visited
            {
                vis[temp.d] = true; //if not then mark it as visited in visited array
                sum += temp.w;  // and add it's weight to sum

                for(int i = 0; i < v; i++)  //this loop checks all its neighbours
                {
                    int weight = graph[temp.d][i];
                    if(!vis[i])
                    {
                        pq.add(new Edge1(temp.d, i,weight));
                    }
                }
            }
        }
        return sum;
    }
}

class Edge1 implements Comparable<Edge1>  //we are implementing Comparable to set the priority on what basis we want to extract value from pq
{
    int s, d, w;
    Edge1(int s, int d, int w)
    {
        this.s = s;
        this.d = d;
        this.w = w;
    }

    public int compareTo(Edge1 that) //Priority queue already has compareTo method, we are overriding it to set our priority
    {
        return this.w - that.w;
    }
}
