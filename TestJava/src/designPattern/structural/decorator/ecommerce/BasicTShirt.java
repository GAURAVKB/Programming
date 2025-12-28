package designPattern.structural.decorator.ecommerce;

// Concrete component
public class BasicTShirt implements TShirt {
    private double cost;
    private String description;

    public BasicTShirt() {
        cost = 20.00;
        description = "Basic T-Shirt";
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





