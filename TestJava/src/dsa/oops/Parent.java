package dsa.oops;

public class Parent {
    int param1;

    public Parent() {
        System.out.println("default constructor parent");
    }

    public Parent(int param1) {
        this.param1 = param1;
        System.out.println("parameterised constructor parent");
    }

    public void m1(){
        System.out.println("Parent m1");
    }
}
