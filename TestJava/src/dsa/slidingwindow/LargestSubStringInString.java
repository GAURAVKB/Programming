package dsa.slidingwindow;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LargestSubStringInString {
    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abcabcbb"));
    }
    //optimize solution
    public static int lengthOfLongestSubstring(String s) {
        int l = 0, r = 0, max = 0;
        Set<Character> set = new HashSet<>();

        while (r < s.length()) {
            char c = s.charAt(r);
            if (!set.contains(c)) {
                set.add(c);
                max = Math.max(max, r - l + 1);
                r++;
            } else {
                set.remove(s.charAt(l));
                l++;
            }
        }
        return max;
    }

    private static int maxSubStringInString(String s) {
        int r = 0;
        int l = 0;
        int max = 0;
        Set<Character> set = new HashSet<>();

        while(r< s.length()){
            char c = s.charAt(r);
            if(!set.contains(c)){
                set.add(c);
                max = Math.max(max, r-l+1);
            }else{
                while(s.charAt(l) != c){
                    set.remove(s.charAt(l));
                    l++;
                }
                l++;
            }
            r++;
        }
        return max;
    }

    /*private static int maxSubStringInString(String in) {// breaking for few testcases
        int maxCount = 0;
        int l = 0, r = 1;
        StringBuilder s = new StringBuilder();
        Map<Character, Integer> map = new HashMap<>();
        while (r < in.length()) {
            char ch = in.charAt(r - 1);
            if(map.containsKey(ch)){
                map.remove(ch);
                s = new StringBuilder(s.substring(1));
                l++;
            }else {
                map.put(ch, 1);
                s.append(ch);
                r++;
            }
            if(s.length() > maxCount){
                maxCount = s.length();
            }
        }
        return maxCount;
    }*/
}
