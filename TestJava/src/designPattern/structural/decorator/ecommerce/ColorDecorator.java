package designPattern.structural.decorator.ecommerce;

// Concrete decorator for color
public class ColorDecorator extends TShirtDecorator {
    private String color;
    private double cost;

    public ColorDecorator(TShirt tShirt, String color) {
        super(tShirt);
        this.color = color;

        if (color.equalsIgnoreCase("white")) {
            cost = 0;
        } else if (color.equalsIgnoreCase("black")) {
            cost = 3;
        } else {
            cost = 5;
        }
    }

    @Override
    public double getCost() {
        return super.getCost() + cost;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " in color " + color;
    }
}
