package Graph;
/*
Everything same as Union by Rank, just here instead of rank array(which was initialized with 0s), we have size array (which is initialized with 1s);
And ONE MORE IMPORTANT DIFFERENCE - in unionBySize() method, when we check which rootParent's size is smaller, and then we assign larger size rootParent as Parent to smaller size rootParent(same as unionByRank)
BUT here additionally we add size of smaller size rootParent to size of larger size rootParent in all 3 comparisons (unlike unionByRank where only when ranks of rootParents were equal we used to increase rank of higher rank rootParent by 1)
*/
import java.util.Scanner;

public class DSU_UnionBySize
{
    static int components;
    static int[] size;
    static int[] parent;

    //constructor to initialize number of components and size and parent array
    public DSU_UnionBySize(int vertices)
    {
        this.components = vertices;
        this.size = new int[vertices];
        this.parent = new int[vertices];

        for(int i = 0; i < vertices; i++)
        {
            parent[i] = i;  //initializing parent array with self-value as initially every vertex is own's parent as they are not connected with each other
            size[i] = 1;    //initializing size array with 1 as initially every vertex is isolated so each vertex size is 1
        }
    }

    //function to find root parent of a vertex
    public static int findRootParent(int vertex)
    {
        if(vertex == parent[vertex])
        {
            return vertex;
        }

        parent[vertex] = findRootParent(parent[vertex]);
        return parent[vertex];
    }

    //function for merging/doing union of two vertices (by size)
    public static void unionBySize(int v1, int v2)
    {
        //S-1: finding root parents
        int rootParent1 = findRootParent(v1);
        int rootParent2 = findRootParent(v2);

        if(rootParent1 == rootParent2) return;  //if both vertices have same rootParent, means they are already in same components so need to do union so return

        components--;   //after each union, number of components decreases by 1;

        //S-2: doing union of the components
        if(size[rootParent1] < size[rootParent2])
        {
            parent[rootParent1] = rootParent2;
            size[rootParent2] += size[rootParent1];
        }
        else if(size[rootParent2] < size[rootParent1])
        {
            parent[rootParent2] = rootParent1;
            size[rootParent1] += size[rootParent2];
        }
        else    //when both of rootParent's sizes are equal then we can consider rootParent to be of smaller size and do things
        {
            parent[rootParent2] = rootParent1;      //here we considered rootParent2 to be of smaller size
            size[rootParent1]  += size[rootParent2];
        }
        //we can write just else instead of else-if and else as in unionBySize both are same
    }


    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int vertices = sc.nextInt();

        DSU_UnionBySize dsu = new DSU_UnionBySize(vertices);

        System.out.println("Number of components initially before any union: " + dsu.components);
        System.out.println("Are first and last vertices in the same component/Can we reach from first vertex to last vertex ? ");
        System.out.println(dsu.findRootParent(0) == dsu.findRootParent(vertices-1));

        dsu.unionBySize(0, vertices-1);

        System.out.println("Number of components after union of first and last vertex: " + dsu.components);
        System.out.println("Are first and last vertices in the same component/Can we reach from first vertex to last vertex ? ");
        System.out.println(dsu.findRootParent(0) == dsu.findRootParent(vertices-1));
    }
}
