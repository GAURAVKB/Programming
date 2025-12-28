package designPattern.behavioral.strategy.solution;

public class Navigation {
    private RouteStrategy routeStrategy;
    public Navigation(RouteStrategy routeStrategy) {
        this.routeStrategy = routeStrategy;
    }
    public void findRoute(String start, String end) {
        routeStrategy.buildRoute(start, end);
    }
}
