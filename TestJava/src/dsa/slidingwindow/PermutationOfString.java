package dsa.slidingwindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PermutationOfString {
    public static void main(String[] args) {
        System.out.println(checkInclusion2("ab", "eidboaoo"));

       // permutationList("abc").forEach(System.out::println);
    }

    public static boolean checkInclusion2(String s1, String s2) {
        Map<Character, Integer> in = new HashMap<>();
        for(int i = 0; i< s1.length(); i++){
            char c = s1.charAt(i);
            if(in.containsKey(c)){
                in.put(c, in.get(c) + 1);
            }else{
                in.put(c, 1);
            }
        }
        Map<Character, Integer> checkMap;

        int l = 0, r = s1.length();
        while(r < s2.length()){
            checkMap = in;
            for(int j = l;j<r; j++){
                char c = s2.charAt(j);
                if(checkMap.containsKey(c)){
                    if(checkMap.get(c) == 1){
                        checkMap.remove(c);
                    }else{
                        checkMap.put(c, checkMap.get(c)-1);
                    }
                }

            }
            if(checkMap.isEmpty()){
                return true;
            }
            l++;
            r++;
        }
        return false;
    }

    public static boolean checkInclusion(String s1, String s2) {

        List<String > list = permutationList(s1);
        int l = 0, r = s1.length();
        while(r <= s2.length()){
            if(list.contains(s2.substring(l,r))){
                return true;
            }
            l++;
            r++;
        }
        return false;
    }

    public static List<String> permutationList(String in){
        return permutation("",in);
    }

    public static List<String> permutation(String pr, String unpr){
        if(unpr.isEmpty()){
            List<String> list= new ArrayList<>();
            list.add(pr);
            return list;
        }
        List<String> stringList = new ArrayList<>();
        char c = unpr.charAt(0);
        for(int i = 0; i<=pr.length();i++){
            stringList.addAll(permutation(pr.substring(0,i)+c+pr.substring(i), unpr.substring(1)));
        }

        return stringList;
    }
}
