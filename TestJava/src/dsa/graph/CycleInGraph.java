package dsa.graph;


import java.util.ArrayList;
import java.util.List;

//approach Undirected graph - 1. Disjoint setunion, 2 BFS, 3 DFS
// approach directed graph - 1. BFS, 2. DFS, 3. Topologocal sort(Kaln's algorithm)
public class CycleInGraph {
    public static void main(String[] args) {
        List<AdjecencyList.Edge> [] graph = new ArrayList[4];
        createGraph((ArrayList<AdjecencyList.Edge>[]) graph);
        boolean [] visited = new boolean[4];
        boolean res = false;
        for(int i=0;i<4;i++){
            if(!visited[i]){
                if(isCycleUndirected(graph, visited, i, -1)){
                    res = true;
                    break;
                }
            }
        }
        System.out.println(res);
    }
    public static boolean isCycleUndirected(List<AdjecencyList.Edge> [] graph, boolean[] visited,
                                            int current, int parent){
        visited[current] = true;
        for(int i = 0; i< graph[current].size();i++){
            int des = graph[current].get(i).des;
            if(visited[des] && des != parent){
                return true;
            }
            if(!visited[des]){
                if(isCycleUndirected(graph, visited, des, current) == true){
                    return true;
                }
            }
        }
        return false;
    }

    public  static void createGraph(ArrayList<AdjecencyList.Edge> [] graph){
        for(int i = 0; i< graph.length; i++){
            graph[i] = new ArrayList<>();
        }
        graph[0].add(new AdjecencyList.Edge(0, 2));

        graph[1].add(new AdjecencyList.Edge(1, 2));
        graph[1].add(new AdjecencyList.Edge(1, 3));

        graph[2].add(new AdjecencyList.Edge(2, 0));
        graph[2].add(new AdjecencyList.Edge(2, 3));
        graph[2].add(new AdjecencyList.Edge(2, 1));


        graph[3].add(new AdjecencyList.Edge(3, 1));
        graph[3].add(new AdjecencyList.Edge(3, 2));
    }

}
