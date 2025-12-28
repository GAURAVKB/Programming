package solid.isp.problem;

/*No client should be forced to depend on methods it does not use.*/
public interface User {
    void placeOrder();
    void cancelOrder();
    void manageUsers();
}
