package Graph;

import java.util.ArrayList;
import java.util.Scanner;

public class Graph_DFS_Traversal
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

        boolean[] vis = new boolean[v];
        for(int i = 0; i < v; i++)
        {
            if(vis[i] == false)
            {
                dfs(graph,vis,0,v,e);
            }
        }
    }

    public static void dfs(ArrayList<ArrayList<Integer>> graph, boolean[] vis, int s, int v, int e)
    {
        vis[s] = true;
        System.out.println(s + " ");
        for(int i = 0; i < graph.get(s).size(); i++)
        {
            if(vis[graph.get(s).get(i)]==false)
            {
                dfs(graph,vis,graph.get(s).get(i),v,e);
            }
        }
    }

}
