package designPattern.structural.decorator.pizza;

// Concrete decorator
public class SideDishDecorator extends DishDecorator {
    private String sideDish;
    private double sideDishCost;

    public SideDishDecorator(Dish dish, String sideDish, double sideDishCost) {
        super(dish);
        this.sideDish = sideDish;
        this.sideDishCost = sideDishCost;
    }

    @Override
    public double getCost() {
        return super.getCost() + sideDishCost;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " with " + sideDish;
    }
}


