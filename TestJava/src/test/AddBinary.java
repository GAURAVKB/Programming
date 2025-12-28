package test;

import java.util.Objects;

public class AddBinary {
    public static void main(String[] args) {
        System.out.println(addBinary("1010","1011"));
    }
    public static String addBinary(String a, String b) {
        String s1 = new StringBuilder(a).reverse().toString();
        String s2 = new StringBuilder(b).reverse().toString();
        StringBuilder res = new StringBuilder();
        int reminder = 0;
        while(!Objects.equals(s1, "") && !Objects.equals(s2, "")){
            int add = Integer.parseInt(String.valueOf(s1.charAt(0))) + Integer.parseInt(String.valueOf(s2.charAt(0))) + reminder;
             res.append(add%2);
             reminder = add/2;
            s1 = s1.substring(1);
            s2 = s2.substring(1);
        }
        while(!s1.isEmpty()){
            res.append((s1.charAt(0) + reminder) % 2);
            int rem = s1.charAt(0) - '0';
            reminder = (rem+reminder)/2;
            s1 = s1.substring(1);
        }
        while(!s2.isEmpty()){
            res.append((s2.charAt(0) + reminder) % 2);
            int rem = s2.charAt(0) - '0';
            reminder = (rem+reminder)/2;
            s2 = s2.substring(1);
        }
        if(reminder>0){
            res = res.append(reminder);
        }
        return res.reverse().toString();
    }
}
