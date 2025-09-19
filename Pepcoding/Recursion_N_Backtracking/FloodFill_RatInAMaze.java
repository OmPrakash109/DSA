package Pepcoding.Recursion_N_Backtracking;

/*
We will solve this using CO means Cells and Options, means from each Cell, what Options do we have.
From any cell, we go in TLDR fashion, means first we try to go Top and then Left and then Down and at last Right.
*/
import java.util.Scanner;

public class FloodFill_RatInAMaze
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();   //number of rows
        int n = sc.nextInt();   //number of columns

        // array/maze to be traversed wherein we have to find the paths from top-left to bottom-right
        int[][] arr = new int[m][n];
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < n; j++)
            {
                arr[i][j] = sc.nextInt();
            }
        }

        boolean[][] vis = new boolean[m][n];    //boolean array to keep track of cells that are visited(true) so that we don't visit them again (they are again marked as unvisited(false) while returning from recursion so that other paths can also be found

        findAllPaths(arr, 0, 0, "", vis);  //arguments - given array/maze, curr cell dimension/starting cell dimension(row number, column number), String storing path so far, visited array

    }

    public static void findAllPaths(int[][] maze, int row, int col, String psf, boolean[][] vis)
    {
        //We are using 'negative base case' as we are making 'stupid' recursive calls, means any of the recursive call can lead us to go to cell that is either outside tht maze or have obstacle or is already visited.
        //negative base case - to handle things like what to do when we either go out of the maze from any side (top-left-bottom-right), or when we encountered an obstacle (here 1), or when we encounter an already visited cell - and in such cases, we'll just return from recursion call without doing anything
        if(row < 0 || col < 0 || row == maze.length || col == maze[0].length || maze[row][col] == 1 || vis[row][col] == true)   //make sure to first check the conditions of checking it inside maze, and then check for obstacle and visited
        {
            return;
        }

        //positive base case - to print the answer
        if(row == maze.length - 1 && col == maze[0].length - 1)
        {
            System.out.println(psf);
            return;
        }

        //marking visited cells by placing 'true'
        vis[row][col] = true;

        //recursive cases
        findAllPaths(maze, row - 1, col, psf + "t", vis);     // T - Top - trying to move 1 place up from current cell - as row number will decrease by 1 and column number will remain same, so 'row - 1' and 'col'
        findAllPaths(maze, row, col - 1, psf + "l", vis);     // L - Left - trying to move 1 place left from current cell - as row number will remain same and column number will decrease by 1, so 'row' and 'col - 1'
        findAllPaths(maze, row + 1, col, psf + "d", vis);    // D - Down - trying to move 1 place down from current cell - row number will increase by 1 and column number will remain same, so 'row + 1' and 'col'
        findAllPaths(maze, row, col + 1, psf + "r", vis);     // R - Right - trying to move 1 place right from current cell - row number will remain same and column number will increase by 1, so 'row' and 'col + 1'

        //unmarking visited cell or making them unvisited again by placing 'false'
        vis[row][col] = false;
    }
}