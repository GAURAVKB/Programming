package designPattern.structural.decorator.payment;

public abstract class PaymentDecorator implements Payment{

    Payment payment;

    public PaymentDecorator(Payment payment) {
        this.payment = payment;
    }

    @Override
    public Double getFinalBill() {
        return payment.getFinalBill();
    }

    public abstract Double getFinalBill(Double bill);
}
