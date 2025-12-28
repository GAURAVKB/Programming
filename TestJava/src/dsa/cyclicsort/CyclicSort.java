package dsa.cyclicsort;

import java.util.Arrays;

public class CyclicSort {
    public static void main(String[] args) {
        Arrays.stream(cyclicSort(new int[]{3, 5, 2, 1, 4})).forEach(System.out::println);
    }

    private static int[] cyclicSort(int[] nums) {
        if(nums.length<=1){
            return nums;
        }
        int i = 0;
        while(i < nums.length){
            if(nums[i] != i+1){
                swap(nums, i, nums[i]-1);
            }else{
                i++;
            }
        }
        return nums;
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
