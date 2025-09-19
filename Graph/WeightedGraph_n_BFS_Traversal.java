package Graph;

import java.util.Scanner;

public class WeightedGraph_n_BFS_Traversal
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int v = sc.nextInt();
        int e = sc.nextInt();
        int[][] graph = new int[v][v];

        for(int i = 0; i < e; i++)  //in ad matrix, we take inputs till number of edges -1
        {
            int s = sc.nextInt();
            int d = sc.nextInt();
            int w = sc.nextInt();

            graph[s][d] = w;
            graph[d][s] = w;
        }

        for(int i = 0; i < v; i++)
        {
            for(int j = 0; j < v; j++)
            {
                System.out.print(graph[i][j] + " ");
            }
            System.out.println();
        }
    }
}
