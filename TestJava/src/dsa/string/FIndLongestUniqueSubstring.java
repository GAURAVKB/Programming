package dsa.string;

import java.util.HashMap;
import java.util.Map;

public class FIndLongestUniqueSubstring {
    public static void main(String[] args) {
        System.out.println(findLongestUniqueString("abcdefabcbb"));
    }
    public static String findLongestUniqueString(String input){
        String res = "";
        for(int i=0; i<input.length();i++){
            Map<Character, Integer> map = new HashMap<>();
            StringBuilder stringBuilder = new StringBuilder();
            for(int j=i;j<input.length(); j++){
                if(!map.containsKey(input.charAt(j))){
                    stringBuilder.append(input.charAt(j));
                    map.put(input.charAt(j),1);
                }else{
                    break;
                }
            }
            if(stringBuilder.length() > res.length()){
                res = stringBuilder.toString();
            }
        }
        return res;
    }
}
