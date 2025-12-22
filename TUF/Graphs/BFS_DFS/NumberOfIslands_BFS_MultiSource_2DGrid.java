package TUF.Graphs.BFS_DFS;

/*
Optimal Approach - Graph Traversal (BFS or DFS) - as to get the number of islands we would be needing to traverse in the grid.
DFS is also acceptable, but in Java, BFS is safer in large grids.
- Number of islands/Number of connected components in a 2D grid = number of times we will be making main DFS/BFS calls.

Number of Islands = number of connected components in 2D matrix/grid(not adjacency matrix/list) representation of graph


(In questions, where we use adjacency list, we make 1D visited array as in adjacency list, nodes are marked as indicesof adjacency list which we can make use of in 1D array AND In questions, where we use adjacency matrix or 2D grid/matrix as in this question, We have to make a 2D visited array, as in adjacency matrix or 2D grid, we have to represent node with (i,j) and not just single index)

- In this question we can't convert the 2D-grid into adjacency list as rows and column indices are not representing nodes but just rows and columns of the grid, as in question contraint they have not told that grid[i][j] == grid[j][i], SO WE ARE NOT TRAVERSING FROM ith NODE to jth NODE BUT WE ARE TRAVERSING FROM one CELL OF GRID TO adjacents CELL OF GRID.

- Also in this question Queue will store the Pair of values as (row, column) so we made a type/class 'Pair' for this.
Note - In this question, the neighbouring lands of a land are the lands adjacent to it horizontally or vertically as mentioned in the question AND NOT diagonally.

-----------In Grid Problems, While solving through BFS or DFS, we mainly play with row anc column numbers of the grid.----------
*/

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class NumberOfIslands_BFS_MultiSource_2DGrid
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] grid = new int[m][n];   //IT IS NOT ADJACENCY MATRIX, IT IS 2D GRID, SO IT CAN'T BE CONVERTED IN ADJACENCY LIST
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < n; j++)
            {
                grid[i][j] = sc.nextInt();
            }
        }

        int numOfIslands = numIslands(grid);
        System.out.println(numOfIslands);
    }

    public static int numIslands(int[][] grid)
    {
        int m = grid.length;
        int n = grid[0].length;

        boolean[][] vis = new boolean[m][n];    //as it is 2D matrix representation of graph, so 2D visited array
        int count = 0;      //to count the number of connected components/number of islands here

        //To get the number of connected components/number of islands, we traverse through the 2D array and if it is '1' and not visited then we make main bfs from with the corresponding (row, column)
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < n; j++)
            {
                if(!vis[i][j] && grid[i][j] == 1)    //for making first bfs call from current component with (row, col) we check if it is already visited or not and ALSO if it land or not AS we can make main bfs call only when it is not visited and it is land.
                {
                    count++;
                    bfs(i, j, grid, vis);
                }
            }
        }
        return count;
    }

    //As we have to check for neighbours in 4 directions(top, right, bottom, left), so we don't need delta nested loop, instead we can make 2 delta Arrays and use single loop.
    static int[] delRow = {-1, 0, 1, 0};        //considering the index of row if we move top, right, bottom, left (in this order)
    static int[] delCol = {0, 1, 0, -1};        //considering the index of column if we move top, right, bottom, left (in this order)
    public static void bfs(int row, int col, int[][] grid, boolean[][] vis)
    {
        int m = grid.length;
        int n = grid[0].length;

        Queue<Pair1> q = new LinkedList<>();    //as Queue have to store pair of values (row, column) so its storage type is 'Pair' that is a user-defined type.
        q.offer(new Pair1(row, col));       //SEEDING - pushing the (row, coL) into Queue
        vis[row][col] = true;       //marking it as visited

        //start traversing till all the Pairs (row,col) of the current component is visited
        while(!q.isEmpty())
        {
            Pair1 pair = q.poll();      //polled the Pair at the front of the Queue
            int currRow = pair.row;     //extracted row from the polled pair
            int currCol = pair.col;     //extracted column from tht polled pair

            //In this question we are not concerned about storing the traversal but counting the number of connected components, so we didn't store it.

            for(int i = 0; i < 4; i++)
            {
                int nbrRow = currRow + delRow[i];
                int nbrCol = currCol + delCol[i];

                //traversing the neighbours of the current Pair of (row, col)
                //for traversing, we apply conditions to make sure that the neighbour cell lies within the boundaries of the grid, and it is not visited earlier and ALSO it is land.
                if(nbrRow >= 0 && nbrRow < m && nbrCol >= 0 && nbrCol < n && !vis[nbrRow][nbrCol] && grid[nbrRow][nbrCol] == 1)
                {
                    vis[nbrRow][nbrCol] = true;
                    q.offer(new Pair1(nbrRow, nbrCol));
                }
            }



            //---if in question we were told that neighbours are in all 8 directions.
            // //As we have to check for neighbours in all the 8 directions (top, top-right, right, bottom-right, bottom, bottom-left, left, top-left), so we can make use of delta nested loop.
            // for(int deltaRow = -1; deltaRow <= 1; deltaRow++)
            // {
            //     for(int deltaCol = -1; deltaCol <= 1; deltaCol++)
            //     {
            //         int nbrRow = currRow + deltaRow;
            //         int nbrCol = currCol + deltaCol;

            //         //traversing the neighbours of the current Pair of (row, col)
            //         //for traversing, we apply conditions to make sure that the neighbour cell lies within the boundaries of the grid, and it is not visited earlier and ALSO it is land.
            //         if(nbrRow >= 0 && nbrRow < m && nbrCol >= 0 && nbrCol < n && vis[nbrRow][nbrCol] == false && grid[nbrRow][nbrCol] == '1')
            //         {
            //             vis[nbrRow][nbrCol] = true;
            //             q.offer(new Pair(nbrRow, nbrCol));
            //         }
            //     }
            // }
        }
    }
}

class Pair1
{
    int row, col;
    public Pair1(int row, int col)
    {
        this.row = row;
        this.col = col;
    }
}
