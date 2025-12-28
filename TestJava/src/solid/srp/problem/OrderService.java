package solid.srp.problem;

//Each class should only one reason to change
public class OrderService {
    public void placeOrder(Order order){
        // 1. Validate order
        if (order.getItems().isEmpty()) throw new RuntimeException("Empty order");

        // 2. Process payment
        PaymentGateway pg = new PaymentGateway();
        pg.charge(order.getPaymentDetails());

        // 3. Send email
        EmailService email = new EmailService();
        email.sendConfirmation(order);
    }
}

/*Why is this a Problem?
Multiple responsibilities:

Business rule (validation)

Payment logic

Communication logic (email)

Hard to maintain:
Any change in email format, payment method, or validation rule requires touching OrderService.

Poor testability:
Unit testing becomes hard—you need to mock multiple unrelated things (emails, payments) even when testing just one part.

Low reusability:
You can't reuse just the validation or payment logic elsewhere unless you duplicate or extract them.*/
