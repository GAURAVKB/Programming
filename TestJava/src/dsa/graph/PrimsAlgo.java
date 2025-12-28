package dsa.graph;

import java.util.ArrayList;
import java.util.PriorityQueue;

public class PrimsAlgo {
    public static void main(String[] args) {
        int V = 4;
        ArrayList<Dijkstra_algorithm.Edge>[] graph = new ArrayList[V];
        createGraph(graph);
        System.out.println(prims(graph, 4));
    }

    public static int prims(ArrayList<Dijkstra_algorithm.Edge>[] graph, int V){
        boolean[] visited = new boolean[V];
        PriorityQueue<Dijkstra_algorithm.Pair> pq = new PriorityQueue<>();
        int cost = 0;
        pq.add(new Dijkstra_algorithm.Pair(0, 0));
        while(!pq.isEmpty()){
            Dijkstra_algorithm.Pair current = pq.remove();
            if(!visited[current.node]){
                visited[current.node] = true;
                cost+=current.path;
                for(int i=0;i<graph[current.node].size();i++){
                    Dijkstra_algorithm.Edge e = graph[current.node].get(i);
                    if(!visited[e.destination]){
                        pq.add(new Dijkstra_algorithm.Pair(e.destination, e.weight));
                    }
                }
            }
        }
        return cost;
    }

    public static void createGraph(ArrayList<Dijkstra_algorithm.Edge>[] graph){
        for(int i = 0; i< graph.length; i++){
            graph[i] = new ArrayList<>();
        }
        graph[0].add(new Dijkstra_algorithm.Edge(0, 1, 10));
        graph[0].add(new Dijkstra_algorithm.Edge(0, 2, 20));
        graph[1].add(new Dijkstra_algorithm.Edge(0, 3, 30));

        graph[1].add(new Dijkstra_algorithm.Edge(1, 2, 40));

        graph[2].add(new Dijkstra_algorithm.Edge(2, 3, 50));
    }
}
