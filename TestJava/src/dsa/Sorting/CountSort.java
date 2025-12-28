package dsa.Sorting;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class CountSort {
    public static void main(String[] args) {
        int[] nums = {1,4,2,4,6,7,4,3};
        //Arrays.stream(countSortUsingArray(nums)).forEach(System.out::println);
        Arrays.stream(countSortUsingHashMap(nums)).forEach(System.out::println);
    }

    private static int[] countSortUsingArray(int[] nums) {
        int max = Arrays.stream(nums).max().getAsInt();
        int[] arr = new int[max];
        for (int i=0;i<nums.length; i++){
            arr[nums[i]-1] = arr[nums[i]-1]+1;
        }
        int index = 0;
        for(int j= 0;j<arr.length;j++){
            for(int k=0;k<arr[j];k++){
                nums[index] = j+1;
                index++;
            }
        }
        return nums;
    }

    private static int[] countSortUsingHashMap(int[] nums){
        int max = Arrays.stream(nums).max().getAsInt();
        Map<Integer, Integer> map = new HashMap<>();
        for(int num : nums){
            if(map.containsKey(num)){
                map.put(num, map.get(num)+1);
            }else{
                map.put(num, 1);
            }
        }
        int index = 0;
        for(int i=1;i<max;i++){
            if(map.containsKey(i)) {
                for (int j = 0; j < map.get(i); j++) {
                    nums[index] = i;
                    index++;
                }
            }
        }
        return nums;
    }
}
