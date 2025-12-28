package designPattern.structural.decorator.ecommerce;

public abstract class TShirtDecorator implements TShirt {
    protected TShirt tShirt;

    public TShirtDecorator(TShirt tShirt) {
        this.tShirt = tShirt;
    }

    @Override
    public double getCost() {
        return tShirt.getCost();
    }

    @Override
    public String getDescription() {
        return tShirt.getDescription();
    }
}
