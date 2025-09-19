package Graph;

import java.util.ArrayList;
import java.util.Scanner;

public class Graph_Implementation_Using_Adjacency_List
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        int v = sc.nextInt();   //number of vertices
        int e = sc.nextInt();   //number of edges

        for(int i = 0; i < v; i++)
        {
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i < e; i++)
        {
            int s = sc.nextInt();
            int d = sc.nextInt();

            graph.get(s).add(d);    //In dynamic array like ArrayList, the indices are assigned only after there are values inside the ArrayList, also by default ArrayList have null values so we added ArrayList to each index above
            graph.get(d).add(s);    //If directed graph then we don't write this line
        }

        for(int i = 0; i < v; i++)  //printing the edges of each vertex
        {
            System.out.println("vertex " + i + ": ");
            for(int j = 0; j < graph.get(i).size(); j++)
            {
                System.out.print(graph.get(i).get(j) + " ");
            }
            System.out.println();
        }
    }
}
