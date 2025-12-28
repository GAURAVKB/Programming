package dsa.oops;

public class staticclass {
    static class Test{
        String name;
        static int age;
        public Test(String name){
            this.name = name;
        }
    }
    public static void main(String[] args) {
        Test t1 = new Test("Gaurav");
        t1.age = 2;
        Test t2 = new Test("Kamal");
        t2.age = 9;
        System.out.println(t1.name+ " "+t1.age);
        System.out.println(t2.name+ " "+t2.age);
    }
}
