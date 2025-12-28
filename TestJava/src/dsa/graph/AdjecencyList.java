package dsa.graph;

import java.util.*;

public class AdjecencyList {
    public static class Edge{
        int src, des;
        public Edge(int src, int des){
            this.src = src;
            this.des = des;
        }
    }
    public static void main(String[] args) {
        List<Edge> [] graph = new ArrayList[4];
        createGraph((ArrayList<Edge>[]) graph);
        //BFS(graph).forEach(System.out::println);call for all broken graph

        /*boolean[] visited = new boolean[4];
        for(int i = 0;i< visited.length;i++){
            if(!visited[i]){
                BFS2(graph, visited, i).forEach(System.out::println);
            }
        }*/

        boolean[] visited = new boolean[4];
        DFS(graph, visited, 0);

        /*boolean[] visited = new boolean[4];
        find(graph, visited, "0", 3, 0);*/

        boolean[] recursionTrace = new boolean[4];
        //boolean iscycleUndirected = isCycleDirected(graph, visited, recursionTrace, 0);

        //for directed graph
        for(int i = 0;i< 4;i++){
            if(!visited[i]) {
                boolean iscycleUndirected = isCycleDirected(graph, visited, recursionTrace, 0);
                if(iscycleUndirected){
                    System.out.println(true);
                }
            }
        }
    }

    public static void find(List<Edge> [] graph, boolean[] visited,
                                           String path, int input, int current){
        if(current == input){
            System.out.println(path);
            return;
        }
        for (int i = 0; i < graph[current].size(); i++) {
            int des = graph[current].get(i).des;
            if(!visited[des]){
                visited[current] = true;
                find(graph, visited, path + des, input, des);
                visited[current] = false;
            }
        }
    }

    public  static void createGraph(ArrayList<Edge> [] graph){
        for(int i = 0; i< graph.length; i++){
            graph[i] = new ArrayList<>();
        }
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 2));
        graph[1].add(new Edge(1, 3));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 3));
        graph[2].add(new Edge(2, 1));


        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 2));
    }

    public static void DFS(List<Edge> [] graph, boolean visited[], Integer current){
        System.out.println(current);
        visited[current] = true;
        for (int i = 0; i < graph[current].size(); i++) {
            Integer e = graph[current].get(i).des;
            if(!visited[e]) {
                DFS(graph, visited, e);
            }
        }
    }

    public static List<Integer> BFS2(List<Edge> [] graph, boolean[] visited, int start){
        if(graph.length < 1){
            return new ArrayList<>();
        }
        List<Integer> res = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();

        queue.add(start);
        while(!queue.isEmpty()){
            int node = queue.remove();
            if(!visited[node]){
                res.add(node);
                visited[node] = true;
                for(Edge e : graph[node]){
                    queue.add(e.des);
                }
            }
        }
        return res;
    }

    /*public static List<Integer> BFS(List<Edge> [] graph){
        if(graph.length < 1){
            return new ArrayList<>();
        }
        List<Integer> res = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();
        boolean[] visited = new boolean[graph.length];
        for(int i = 0; i< visited.length; i++){
            visited[i] = false;
        }

        queue.add(graph[0].get(0).src);
        while(!queue.isEmpty()){
            int node = queue.remove();
            if(visited[node] ==  false){
                res.add(node);
                visited[node] = true;
                for(Edge e : graph[node]){
                    queue.add(e.des);
                }
            }
        }
        return res;
    }*/

    public static boolean isCycleDirected(List<Edge>[] graph, boolean[] visited,
                                          boolean []rec, int current){
        visited[current] = true;
        rec[current] = true;
        for(int i =0; i< graph[current].size(); i++){
            Integer des = graph[current].get(i).des;
            if(rec[des] == true){
                return true;
            }else{
                isCycleDirected(graph, visited, rec, des);
            }
        }

        rec[current] = false;
        return false;
    }

    //directed acyclic graph(DAG)
    public List<Integer> topologicalSort(List<Edge>[] graph,  Integer V){
        List<Integer> res = new ArrayList<>();
        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < V; i++) {
            if(visited[i]==false){
                topologicalSortUtil(graph,  visited, i, stack);
            }
        }
        while (!stack.isEmpty()){
            res.add(stack.pop());
        }
        return res;
    }

    private void topologicalSortUtil(List<Edge>[] graph,  boolean[] visited, int curr, Stack<Integer> stack){
        visited[curr] = true;
        for (int i = 0; i < graph[curr].size(); i++) {
            int e = graph[curr].get(i).des;
            if(!visited[e]){
                topologicalSortUtil(graph, visited, e, stack);
            }
        }
        stack.push(curr);
    }

}
