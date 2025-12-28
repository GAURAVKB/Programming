package solid.srp.solution;

import solid.srp.problem.Order;

public class OrderService {
    private final OrderValidator validator;
    private final PaymentProcessor paymentProcessor;
    private final EmailService emailService;

    public OrderService(OrderValidator validator, PaymentProcessor paymentProcessor, EmailService emailService) {
        this.validator = validator;
        this.paymentProcessor = paymentProcessor;
        this.emailService = emailService;
    }

    public void placeOrder(Order order) {
        validator.validate(order);
        paymentProcessor.process(order);
        emailService.sendConfirmation(order);
    }
}

/*
Smaller, focused classes

Easier testing (mock each service individually)

More reusable and maintainable

Each class has only one reason to change*/

