package designPattern.structural.decorator.ecommerce;

// Concrete decorator for size
public class SizeDecorator extends TShirtDecorator {
    private String size;
    private double cost;

    public SizeDecorator(TShirt tShirt, String size) {
        super(tShirt);
        this.size = size;

        if (size.equalsIgnoreCase("S")) {
            cost = 0;
        } else if (size.equalsIgnoreCase("M")) {
            cost = 2;
        } else if (size.equalsIgnoreCase("L")) {
            cost = 4;
        } else {
            cost = 6;
        }
    }

    @Override
    public double getCost() {
        return super.getCost() + cost;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " in size " + size;
    }
}
