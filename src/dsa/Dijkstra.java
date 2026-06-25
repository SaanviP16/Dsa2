package dsa;

import java.util.*;

public class Dijkstra {

    static final int V = 5;

    public void shortestPath(int graph[][],
                             int src,
                             int dest) {

        int dist[] = new int[V];
        int parent[] = new int[V];

        boolean visited[] =
                new boolean[V];

        Arrays.fill(
                dist,
                Integer.MAX_VALUE);

        Arrays.fill(
                parent,
                -1);

        dist[src] = 0;

        for(int count=0;
            count<V-1;
            count++) {

            int u =
                    minDistance(
                            dist,
                            visited);

            visited[u] = true;

            for(int v=0;
                v<V;
                v++) {

                if(!visited[v]
                        &&
                        graph[u][v] != 0
                        &&
                        dist[u] != Integer.MAX_VALUE
                        &&
                        dist[u]
                                +
                                graph[u][v]
                                <
                                dist[v]) {

                    dist[v] =
                            dist[u]
                                    +
                                    graph[u][v];

                    parent[v] = u;
                }
            }
        }

        printPath(
                dist,
                parent,
                src,
                dest);
    }

    int minDistance(
            int dist[],
            boolean visited[]) {

        int min =
                Integer.MAX_VALUE;

        int minIndex = -1;

        for(int v=0;
            v<V;
            v++) {

            if(!visited[v]
                    &&
                    dist[v] <= min) {

                min = dist[v];

                minIndex = v;
            }
        }

        return minIndex;
    }

    void printPath(
            int dist[],
            int parent[],
            int src,
            int dest) {

        String[] venues = {

                "Auditorium",
                "Library",
                "Cafeteria",
                "Sports Complex",
                "Seminar Hall"
        };

        System.out.println(
                "\nShortest Distance = "
                        +
                        dist[dest]
                        +
                        " km");

        ArrayList<Integer> path =
                new ArrayList<>();

        for(int v = dest;
            v != -1;
            v = parent[v]) {

            path.add(v);
        }

        Collections.reverse(path);

        System.out.println(
                "\nShortest Path:");

        for(int i=0;
            i<path.size();
            i++) {

            System.out.print(
                    venues[path.get(i)]);

            if(i < path.size()-1) {

                System.out.print(
                        " -> ");
            }
        }

        System.out.println();
    }
}