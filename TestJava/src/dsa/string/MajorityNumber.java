package dsa.string;

import java.util.HashMap;
import java.util.Map;

public class MajorityNumber {
    public static void main(String[] args) {
        System.out.println(majorityElement(new int[]{1, 1, 1, 3}));
    }
    public static int majorityElement(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int num : nums){
            if(map.containsKey(num)){
                int val = map.get(num)+1;
                map.put(num, val);
                if((map.get(num))>nums.length/2){
                    return num;
                }
            }else{
                map.put(num,1);
            }
        }
        return 0;

    }
}
