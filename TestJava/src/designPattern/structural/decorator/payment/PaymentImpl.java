package designPattern.structural.decorator.payment;

public class PaymentImpl implements Payment{
    Double price;

    public PaymentImpl() {
        this.price = 1000.0;
    }

    @Override
    public Double getFinalBill() {
        return price;
    }
}
