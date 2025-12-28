package designPattern.behavioral.strategy.solution;

class AvoidTollsRoute implements RouteStrategy {
    public void buildRoute(String start, String end) {
        System.out.println("Calculating route avoiding tolls from " + start + " to " + end);
    }
}
