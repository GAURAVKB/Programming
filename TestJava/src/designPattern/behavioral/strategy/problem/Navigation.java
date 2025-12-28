package designPattern.behavioral.strategy.problem;
/*The Strategy Pattern is a behavioral design pattern that allows you to define a f
amily of algorithms, encapsulate each one, and make them interchangeable.
The client (context) can select the algorithm at runtime without modifying the code.

In simple terms:
Instead of writing many if-else statements for different behaviors,
you encapsulate each behavior in its own class and make them swappable.*/
public class Navigation {
    public void findRoute(String type, String start, String end) {
        if (type.equals("FASTEST")) {
            System.out.println("Calculating fastest route from " + start + " to " + end);
        } else if (type.equals("SHORTEST")) {
            System.out.println("Calculating shortest route from " + start + " to " + end);
        } else if (type.equals("AVOID_TOLLS")) {
            System.out.println("Calculating route avoiding tolls from " + start + " to " + end);
        }
        // ❌ More route options → more if-else
    }
}
