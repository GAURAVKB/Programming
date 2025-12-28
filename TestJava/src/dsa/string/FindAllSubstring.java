package dsa.string;

import java.util.ArrayList;

public class FindAllSubstring {
    public static void main(String args[]){
        String in = "abc";
        ArrayList<String> op = findPermutation(in, 0, in.length());
        op.stream().forEach(System.out::println);
    }

    public static ArrayList<String> findPermutation(String in, int start, int end ){
        if(in.isBlank() || in.isEmpty()){
            ArrayList<String> op = new ArrayList<>();
            op.add("");
            return op;
        }
        char c = in.charAt(0);
        String s = in.substring(1);
        ArrayList<String> permutation = findPermutation(s, 0, s.length());
        ArrayList<String> op = new ArrayList<>();
        for(int i=0;i<permutation.size();i++){
            op.add(c+permutation.get(i));
            op.add(permutation.get(i));
        }
        return op;
    }
}
