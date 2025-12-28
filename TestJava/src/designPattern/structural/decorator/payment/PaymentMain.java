package designPattern.structural.decorator.payment;

public class PaymentMain {
    public static void main(String [] rgs){
       Payment pay = new Coupon(new DiscountPayment(new PaymentImpl()));
       Double value = pay.getFinalBill();
       System.out.println(value);
    }
}
