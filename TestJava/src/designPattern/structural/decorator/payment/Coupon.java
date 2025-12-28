package designPattern.structural.decorator.payment;

public class Coupon extends PaymentDecorator {
    float discount = 100;
    public Coupon(Payment payment) {
        super(payment);
        this.discount = 100;
    }

    @Override
    public Double getFinalBill(Double bill) {
        return super.getFinalBill() - discount;
    }
}
