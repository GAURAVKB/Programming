package designPattern.structural.decorator.payment;

public class DiscountPayment extends PaymentDecorator{
    float discount = 0.1f;
    public DiscountPayment(Payment payment) {
        super(payment);
        this.discount = 0.1f;
    }

    @Override
    public Double getFinalBill(Double bill) {
        return super.getFinalBill() - super.getFinalBill()*discount;
    }
}
