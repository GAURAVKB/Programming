package dsa.oops;

public class ParentChildMain {
    public static void main(String args[]){
        Parent p = new Child();
        p.m1();
        //p.m2();compile time
        //Child c = new Parent();//compile time
        //Child c1 =(Child) new Parent();//runtime error

        //Parent p2 = new Child();//
        //Parent p3 = new Child(5);//

    }
}
