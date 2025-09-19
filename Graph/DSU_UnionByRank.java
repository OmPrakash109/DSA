package Graph;

import java.util.Scanner;

public class DSU_UnionByRank {
    public static int components;   //declaring components variable and parent and rank array as global so that they can be used in any method (without the need of passing as parameter)
    public static int[] parent;
    public static int[] rank;

    //constructor for defining parent and rank array with default values (by passing number of vertices)
    DSU_UnionByRank(int vertices)
    {
        components = vertices;
        this.parent = new int[vertices];    //defining the parent and rank array with size = number of vertices
        this.rank = new int[vertices];

        for(int i = 0; i < vertices; i++)   //filling default values for parent and rank arrays
        {
            this.parent[i] = i; //initializing parent array with self values as all vertices are self-parent initially as they are being considered individual components
            this.rank[i] = 0;   //initializing rank array with 0 as each vertex have same rank initially as 0
        }
    }

    //function to find root parent of a vertex
    public static int findRootParent(int vertex)
    {
        //base case - when we reach to vertex which is parent of itself (self-parent)
        if(vertex == parent[vertex])
        {
            return vertex;
        }

        //recursive case - asking the parent of vertex for it's parent as parent of parent will be vertex parent also
        parent[vertex] = findRootParent(parent[vertex]);    //storing the return of each recursive call return for doing path compression(attaching each vertex directly to its parent)
        return parent[vertex];  //returning the root parent of asked vertex
    }


    //function for doing Union by Rank
    public static void unionByRank(int v1, int v2)
    {
        //S-1: finding root parents
        int rootParent1 = findRootParent(v1);
        int rootParent2 = findRootParent(v2);

        if(rootParent1 == rootParent2)  // if root Parent of both the vertices are same means they are already attached so union is already done so do nothing and return;
        {
            return;
        }

        components--;   //as after each union, number of components will reduce by 1

        //S-2: doing union of the components
        if (rank[rootParent1] < rank[rootParent2]) {    //if rank of rootParent1 is lesser than rank of rootParent2 then rootParent2 will become the parent of rootParent1
            parent[rootParent1] = rootParent2;
        }
        else if(rank[rootParent2] < rank[rootParent1])  //else if rank of rootParent2 is lesser than rank of rootParent1 then rootParent1 will become parent of rootParent2
        {
            parent[rootParent2] = rootParent1;
        }
        else    //if rank of both the rootParents of the two vertices are equal then we consider any as lesser rank rootParent and similarly as before, assign higher rank rootParent as parent of lesser rank rootParent and IMPORTANTLY increase the rank of higher rank rootParent (whichever we chose) by 1.
        {
            parent[rootParent1] = rootParent2;  //assuming rootParent1 is of lower rank
            rank[rootParent2]++;    //ALSO in this case, increasing the higher rank rootParent's rank (rootParent2) by 1;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int vertices = sc.nextInt();
        DSU_UnionByRank dsu = new DSU_UnionByRank(vertices);

        //we are taking first and last vertex just for example, it can be any
        System.out.println("Number of components initially before union of any vertices: " + dsu.components);
        System.out.println("Are first and last vertices in the same component/Can we reach from first vertex to last vertex ? ");
        System.out.println(dsu.findRootParent(0) == dsu.findRootParent(vertices-1));

        dsu.unionByRank(0,vertices-1);  //connecting/merging first and last vertex in same component

        System.out.println("Number of components after doing union(by rank) of first and last vertex: " + dsu.components);
        System.out.println("Are first and last vertices in the same component/Can we reach from first vertex to last vertex ? ");
        System.out.println(dsu.findRootParent(0) == findRootParent(vertices - 1));
    }
}