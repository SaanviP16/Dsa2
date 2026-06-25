package dsa;

import java.util.*;

public class EventGraph {

   

	private int vertices;

    private LinkedList<Integer>[] adj;

    public EventGraph(int vertices) {

        this.vertices = vertices;

        adj = new LinkedList[vertices];

        for(int i=0;i<vertices;i++) {

            adj[i] = new LinkedList<>();
        }
    }

    public void addEdge(int src,int dest) {

        adj[src].add(dest);

        adj[dest].add(src);
    }

    public void BFS(int start) {

        boolean[] visited =
                new boolean[vertices];

        Queue<Integer> queue =
                new LinkedList<>();

        visited[start] = true;

        queue.add(start);

        while(!queue.isEmpty()) {

            int node =
                    queue.poll();

            System.out.print(
                    node + " ");

            for(int neighbour :
                    adj[node]) {

                if(!visited[neighbour]) {

                    visited[neighbour] = true;

                    queue.add(neighbour);
                }
            }
        }
    }

    public void DFS(int start) {

        boolean[] visited =
                new boolean[vertices];

        dfsUtil(start,visited);
    }

    private void dfsUtil(
            int node,
            boolean[] visited) {

        visited[node] = true;

        System.out.print(
                node + " ");

        for(int neighbour :
                adj[node]) {

            if(!visited[neighbour]) {

                dfsUtil(
                        neighbour,
                        visited);
            }
        }
    }public void shortestPathBFS(int start, int end) {

        boolean visited[] = new boolean[vertices];
        int parent[] = new int[vertices];

        Arrays.fill(parent, -1);

        Queue<Integer> q = new LinkedList<>();

        visited[start] = true;
        q.add(start);

        while(!q.isEmpty()) {

            int node = q.poll();

            if(node == end)
                break;

            for(int nbr : adj[node]) {

                if(!visited[nbr]) {

                    visited[nbr] = true;
                    parent[nbr] = node;
                    q.add(nbr);
                }
            }
        }

        if(!visited[end]) {

            System.out.println("No Path Found");
            return;
        }

        ArrayList<Integer> path =
                new ArrayList<>();

        for(int v = end; v != -1; v = parent[v]) {

            path.add(v);
        }

        Collections.reverse(path);

        System.out.println("\nShortest Path:");

        for(int i=0;i<path.size();i++) {

            System.out.print(path.get(i));

            if(i < path.size()-1)
                System.out.print(" -> ");
        }

        System.out.println();
    }

}