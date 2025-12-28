package designPattern.structural.decorator.ecommerce;

public class ShirtMain {
    public static void main(String args[]){
        TShirt tShirt = new SizeDecorator(new ColorDecorator(new BasicTShirt(), "black"), "L");
        Double value = tShirt.getCost();
        System.out.println(tShirt.getDescription());
        System.out.println(value);
    }
}
