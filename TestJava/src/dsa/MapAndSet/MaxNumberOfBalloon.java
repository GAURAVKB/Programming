package dsa.MapAndSet;

import java.util.HashMap;
import java.util.Map;

public class MaxNumberOfBalloon {
    public static void main(String[] args) {
        System.out.println(maxNumberOfBalloons("nlaebolko"));
    }
    public static int maxNumberOfBalloons(String text) {
        Map<Character, Integer> map = new HashMap<>();
        for(char c : text.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        Integer count = map.getOrDefault('b', 0);
        for(char c: new char[]{'a', 'l', 'o', 'n'} ){
            int length = map.getOrDefault(c, 0);
            if(c == 'l' || c == '0'){
                count = Math.min(count, length/2);
            }else{
                count = Math.min(count, length);
            }
        }
        return count;
    }
}
