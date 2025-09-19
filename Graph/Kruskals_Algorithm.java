package Graph;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Kruskals_Algorithm
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int v = sc.nextInt();
        int e = sc.nextInt();
        ArrayList<Edge2> graph = new ArrayList<>();

        for(int i = 0; i < e; i++)
        {
            int s = sc.nextInt();
            int d = sc.nextInt();
            int w = sc.nextInt();

            //Edge list graph
            graph.add(new Edge2(s,d,w));
        }
        int res = kruskal(graph, v, e); //calling the kruskals method which will return the cost of mst
        System.out.println(res);

    }

    public static int kruskal(ArrayList<Edge2> graph, int v, int e)    //'static' as this method is within the main class, all methods and data member fns inside main class are 'static'
    {
        int sum = 0;
        graph.sort(Comparator.comparingInt(ed->ed.w));  //overiding ArrayList comparator method to sort on the basis of weight (in prims, we had overridden pq comparator method)

        int[] vertex = new int[v];

        //first assuming every node connected to itself
        for(int i = 0; i < v; i++)
        {
            vertex[i] = i;
        }

//        checking if both reaches to the same index and loop is present or not
        for(Edge2 edge : graph)
        {
            int s = findEndNode(vertex, edge.s);
            int d = findEndNode(vertex, edge.d);

            if(s != d)  //as if equal, means loop is there so ignore, and do this to add to get result of kruskal
            {
                sum += edge.w;
                vertex[s] = d;  //after adding in sum, store des in source index
            }
        }
        return sum;
    }

    public static int findEndNode(int[] vertex, int index)
    {
        if(vertex[index] == index)
        {
            return index;
        }
        return findEndNode(vertex, vertex[index]);
    }
}


class Edge2
{
    int s,d,w;
    Edge2(int s, int d, int w)
    {
        this.s = s;
        this.d = d;
        this.w = w;
    }
}