package dsa.Sorting;

import java.util.*;

public class RadixSort {
    public static void main(String[] args) {
        Arrays.stream(radixSort(new int[]{29,83,471,36,91,8})).forEach(System.out::println);
    }

    private static int[] radixSort(int[] nums) {
        int length = 0;
        for(int num : nums){
            int numlength = 0;
            while(num != 0){
                num = num/10;
                numlength++;
            }
            if(length < numlength)
                length = numlength;
        }

        int exp = 1;
        for(int i=0;i<length;i++){
            Map<Integer, List<Integer>> map = new HashMap<>();
            for(int num : nums){
                int digit = (num/exp)%10;
                if(!map.containsKey(digit)){
                    map.put(digit, new ArrayList<>());
                }
                map.get(digit).add(num);
            }
            int index = 0;
            for(int j = 0; j< 10; j++){
                if(map.containsKey(j)){
                    for(int num : map.get(j)){
                        nums[index++] = num;
                    }
                }
            }
            exp*=10;
        }
        return nums;
    }
}
