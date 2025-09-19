//package BackTracking;
//
//import java.util.Scanner;
//
//public class RatInAMaze
//{
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//
//        int[][] maze = new int[n][n];
//        int[][] path = new int[n][n];
//
//        for(int i = 0; i < n; i++)
//        {
//            for(int j = 0; j < n; j++)
//            {
//                maze[i][j] = sc.nextInt();
//                path[i][j] = 0;
//            }
//        }
//
//        solveMaze(maze, path, n, 0, 0);
//        for(int i = 0; i < n; i++)
//        {
//            for(int j = 0; j < n; j++)
//            {
//                System.out.println(path[i][j] + " ");
//            }
//            System.out.println();
//        }
//    }
//
//    public static boolean void solveMaze(int[][] maze, int[][] path, int n, int row, int col)
//    {
//        //goal
//        if(row == n-1 && col == n-1)
//        {
//            path[row][col] = 1;
//            return true;
//        }
//
//        //Exploration
//        if(isSafe(row, col, maze))
//        {
//            //Action
//            path[row][col] = 1;
//            //Recursive call
//            if(solveMaze(maze, path, n, row+1, col) || solveMaze(maze, path, n, row, col+1))
//            {
//                return true;
//            }
//
//            //undo - if any of above 2 directions returning true, no need to do undo again
//            path[row][col] = 0;
//        }
//        return false;
//    }
//
//    public boolean isSafe(int row, int col, int[][] maze, int n)
//    {
//        if(row>=0 && col <= 0 && row < n && col < n && maze[row][col] == 1)
//        {
//            return
//        }
//    }
//}
