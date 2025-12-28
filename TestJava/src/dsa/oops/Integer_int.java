package dsa.oops;

public class Integer_int {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        swapInt(a,b);
        System.out.println(a+" "+b);
        Integer a1 = 10;
        Integer b1 = 20;
        swapInt(a1,b1);
        System.out.println(a1+" "+b1);
    }
    static void swapInt(Integer a, Integer b){
        Integer temp = a;
        a = b;
        b = temp;
    }
    static void swapInteger(int a, int b){
        int temp = a;
        a = b;
        b = temp;
    }
}
