package dsa.MapAndSet;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    /*Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.

    You may assume that each input would have exactly one solution, and you may not use the same element twice.

    You can return the answer in any order.*/
    public static void main(String[] args) {
            System.out.println(Arrays.toString(twoSum(new int[]{3,2,4}, 6)));
    }
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0;i<nums.length; i++){
            map.put(target - nums[i], i);
        }
        for(int j = 0; j< nums.length; j++){
            if(map.containsKey(nums[j]) && map.get(nums[j]) != j){
                if(map.get(nums[j]) > j){
                    return new int[]{j, map.get(nums[j])};
                }else{
                    return new int[]{map.get(nums[j]),j};
                }
            }
        }
        return new int[]{};
    }
}
