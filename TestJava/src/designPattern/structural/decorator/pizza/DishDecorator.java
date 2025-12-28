package designPattern.structural.decorator.pizza;


// The decorator interface
public abstract class DishDecorator implements Dish {
    protected Dish dish;

    public DishDecorator(Dish dish) {
        this.dish = dish;
    }

    @Override
    public double getCost() {
        return dish.getCost();
    }

    @Override
    public String getDescription() {
        return dish.getDescription();
    }
}
