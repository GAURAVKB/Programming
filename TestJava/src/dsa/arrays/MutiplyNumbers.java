package dsa.arrays;

import java.util.Scanner;

public class MutiplyNumbers {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int result = multiply (a,b);
        System.out.println(result);
    }

    public static int multiply (int a,int b){
        int res = a*b;
        return res;
    }

}
