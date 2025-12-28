package dsa.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Dijkstra_algorithm {
    public static class Edge{
        int source;
        int destination;
        int weight;
        public Edge(int src, int des, int wt){
            this.source = src;
            this.destination = des;
            this.weight = wt;
        }
    }

    public static class Pair implements Comparable<Pair>{
        int node;
        int path;
        public Pair(int node, int path){
            this.node = node;
            this.path = path;
        }

        @Override
        public int compareTo(Pair pair) {
            return this.path - pair.path;
        }
    }

    public static void main(String[] args) {
        int V = 6;
        List<Edge>[] graph = new ArrayList[V];
        createGraph((ArrayList<Edge>[]) graph);
        Arrays.stream(dijkstra(graph, 0, V)).forEach(System.out::println);
    }

    public static int[] dijkstra(List<Edge> [] graph, int src, int V){
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        pq.add(new Pair(src, 0));
        int [] distance = new int[V];
        boolean[] visited = new boolean[V];
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[src] = 0;

        while(!pq.isEmpty()){
            Pair current = pq.remove();
            if(!visited[current.node]) {
                visited[current.node] = true;
                for (int i = 0; i < graph[current.node].size(); i++) {
                    Edge e = graph[current.node].get(i);
                    if (!visited[e.destination] && distance[e.destination] > distance[e.source] + e.weight) {
                        distance[e.destination] = distance[e.source] + e.weight;
                        pq.add(new Pair(e.destination, distance[e.destination]));
                    }
                }
            }
        }
        return distance;
    }

    public  static void createGraph(ArrayList<Edge>[] graph){
        for(int i = 0; i< graph.length; i++){
            graph[i] = new ArrayList<>();
        }
        graph[0].add(new Edge(0, 1, 2));
        graph[0].add(new Edge(0, 2, 4));

        graph[1].add(new Edge(1, 3, 7));
        graph[1].add(new Edge(1, 2, 1));

        graph[2].add(new Edge(2, 4, 3));

        graph[3].add(new Edge(3, 5, 1));

        graph[4].add(new Edge(4, 3, 2));
        graph[4].add(new Edge(4, 5, 5));
    }
}
