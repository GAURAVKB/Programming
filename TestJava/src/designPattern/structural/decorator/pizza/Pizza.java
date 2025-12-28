package designPattern.structural.decorator.pizza;

public class Pizza implements Dish {
    private String description;
    private double cost;

    public Pizza() {
        description = "Pizza";
        cost = 8.99;
    }

    @Override
    public double getCost() {
        return cost;
    }

    @Override
    public String getDescription() {
        return description;
    }
}



