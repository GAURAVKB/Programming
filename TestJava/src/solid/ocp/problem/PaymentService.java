package solid.ocp.problem;

/*Software entities should be open for extension, but closed for modification.*/

public class PaymentService {
    public void pay(String type) {
        if (type.equals("CREDIT")) { /* logic */ }
        else if (type.equals("PAYPAL")) { /* logic */ }
    }
}
