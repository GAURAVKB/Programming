package tricky;

public class IABChild implements IA, IB{
    @Override
    public void print() {
        System.out.println("Calling child");
    }
}
