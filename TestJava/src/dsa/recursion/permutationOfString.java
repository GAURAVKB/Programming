package dsa.recursion;

import java.util.ArrayList;

public class permutationOfString {
    public static void main(String args[]){
        String in = "abc";
        ArrayList<String> op = findPermutation(in);
        op.forEach(System.out::println);
    }

    public static ArrayList<String> findPermutation(String in){
        ArrayList<String> op = new ArrayList<>();
        for(int i=0;i<in.length();i++){
            //op.add(in);
            for(int j=i+1;j<in.length();j++){
                char[] charArray = in.toCharArray();
                char temp = charArray[i];
                charArray[i] = charArray[j];
                charArray[j] = temp;
                String s = new String(charArray);
                op.add(s);
            }
        }
        return op;
    }
}
