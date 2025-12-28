package designPattern.behavioral.strategy.solution;

class FastestRoute implements RouteStrategy {
    public void buildRoute(String start, String end) {
        System.out.println("Calculating fastest route from " + start + " to " + end);
    }
}
