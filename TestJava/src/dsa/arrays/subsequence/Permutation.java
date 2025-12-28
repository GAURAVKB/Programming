package dsa.arrays.subsequence;

import java.util.ArrayList;
import java.util.List;

public class Permutation {
    public static void main(String[] args) {
        permutation("", "abc");
//        List<String> res = permutationList("", "abc");
//        res.forEach(System.out::println);
    }

    static void permutation(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char c = up.charAt(0);
        for(int i=0; i <= p.length(); i++){
            permutation(p.substring(0,i)+c+p.substring(i), up.substring(1));
        }
    }

    static List<String> permutationList(String p, String up){
        if(up.isEmpty()){
            //System.out.println(p);
            List<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        List<String> ans = new ArrayList<>();
        char c = up.charAt(0);
        for(int i=0; i <= p.length(); i++){
            ans.addAll(permutationList(p.substring(0,i)+c+p.substring(i), up.substring(1)));
        }
        return ans;
    }
}
