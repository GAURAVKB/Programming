package designPattern.structural.decorator.pizza;

public class PizzaMain {
    public static void main(String args[]){
        Dish pizza = new Pizza();
        System.out.println(pizza.getDescription() + ": $" + pizza.getCost());

        pizza = new SideDishDecorator(pizza, "Salad", 2.99);
        System.out.println(pizza.getDescription() + ": $" + pizza.getCost());
    }
}
