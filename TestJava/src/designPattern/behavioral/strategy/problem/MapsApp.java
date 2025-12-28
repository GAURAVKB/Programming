package designPattern.behavioral.strategy.problem;

public class MapsApp {
    public static void main(String[] args) {
        Navigation nav = new Navigation();
        nav.findRoute("FASTEST", "Delhi", "Agra");
        nav.findRoute("AVOID_TOLLS", "Delhi", "Jaipur");
    }
}
