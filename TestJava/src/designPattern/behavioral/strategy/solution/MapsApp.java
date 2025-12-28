package designPattern.behavioral.strategy.solution;

public class MapsApp {
    public static void main(String[] args) {
        Navigation nav1 = new Navigation(new FastestRoute());
        nav1.findRoute("Delhi", "Agra");

        Navigation nav2 = new Navigation(new AvoidTollsRoute());
        nav2.findRoute("Delhi", "Jaipur");
    }
}
