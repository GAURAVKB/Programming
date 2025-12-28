package designPattern.behavioral.strategy.solution;

class ShortestRoute implements RouteStrategy {
    public void buildRoute(String start, String end) {
        System.out.println("Calculating shortest route from " + start + " to " + end);
    }
}