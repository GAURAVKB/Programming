package solid.dip.solution;

import solid.srp.problem.Order;

public class OrderService {
    private final PaymentGateway paymentGateway;

    public OrderService(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public void processPayment(Order order) {
        paymentGateway.charge(order.getAmount());
    }
}

/*OrderService is flexible and testable

You can easily inject mock gateways during testing

Adding new gateways doesn’t require changing OrderService → Open/Closed Principle too!

Promotes loose coupling and clean architecture*/

