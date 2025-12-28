package dsa.arrays;

import java.util.Arrays;

public class RemoveDuplicate {

    public static void main(String args[]){
        RemoveDuplicate removeDuplicate = new RemoveDuplicate();
        System.out.println(removeDuplicate.removeDuplicates(new int[]{0,0,1,1,1,2,2,3,3,4}));
    }
    public int removeDuplicates(int[] nums) {
        int last = nums.length-1;
        int first = 1;
        while(first!=last){
            if(nums[first-1] == nums[first]){
                nums[first] = nums[last];
                nums[last] = Integer.MAX_VALUE;
                last--;
            }else{
                first++;
            }
        }
        Arrays.sort(nums);
        Arrays.stream(nums).forEach(System.out::println);
        return last;
    }
}
