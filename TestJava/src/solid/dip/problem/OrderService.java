package solid.dip.problem;

import solid.srp.problem.Order;

/*High-level modules should not depend on low-level modules.
Both should depend on abstractions.*/

/*Depend on abstractions, not on concrete implementations.*/
public class OrderService {
    RazorpayGateway razorpay = new RazorpayGateway();

    public void processPayment(Order order) {
        razorpay.charge(order.getAmount());
    }
}
/*OrderService is tightly coupled to RazorpayGateway

Hard to switch to PayPal, Stripe, etc.

Cannot unit test without a real Razorpay connection*/
