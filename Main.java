import java.util.*;

public class Main {

    private int vertices;
    private LinkedList<Integer>[] adjList;

    Main(int v) {
        vertices = v;
        adjList = new LinkedList[v];

        for (int i = 0; i < v; i++)
            adjList[i] = new LinkedList<>();
    }

    void addEdge(int v, int w) {
        adjList[v].add(w);
        adjList[w].add(v);
    }

    void BFS(int start) {

        boolean visited[] = new boolean[vertices];

        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {

            int s = queue.poll();

            System.out.print(s + " ");

            for (int n : adjList[s]) {

                if (!visited[n]) {

                    visited[n] = true;
                    queue.add(n);
                }
            }
        }
    }

    void DFSUtil(int v, boolean visited[]) {

        visited[v] = true;

        System.out.print(v + " ");

        for (int n : adjList[v]) {

            if (!visited[n])
                DFSUtil(n, visited);
        }
    }

    void DFS(int v) {

        boolean visited[] = new boolean[vertices];

        DFSUtil(v, visited);
    }

    public static void main(String args[]) {

        Main g = new Main(5);

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 4);

        System.out.println("BFS Traversal:");
        g.BFS(0);

        System.out.println();

        System.out.println("DFS Traversal:");
        g.DFS(0);
    }
}
