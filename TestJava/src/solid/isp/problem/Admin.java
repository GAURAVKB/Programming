package solid.isp.problem;

public class Admin implements User {
    public void placeOrder() {} // empty
    public void cancelOrder() {} // empty
    public void manageUsers() { /* logic */ }
}
/*Clients are forced to implement methods they don’t use*/
