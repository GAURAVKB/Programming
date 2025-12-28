package dsa.oops;

public class Child extends Parent{
    int param1;

    public Child() {
        System.out.println("default constructor child");
    }

    public Child(int param1) {
        this.param1 = param1;
        System.out.println("parameterised constructor child");
    }
    public void m2(){
        System.out.println("Child's m2 method");
    }
}
