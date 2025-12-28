package solid.ocp.solution;

class CreditCardPayment{
    public void ProcessPayment(Payment payment) {
        payment.pay();
    }
}