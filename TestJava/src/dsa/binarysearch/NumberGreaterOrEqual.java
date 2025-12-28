package dsa.binarysearch;

public class NumberGreaterOrEqual {
    public static void main(String[] args) {
        int [] nums = {1,2,4,6,7,9,11};
        System.out.println(findNumberGreaterOrEqualTarget(nums,10));
    }
    static int findNumberGreaterOrEqualTarget(int[] nums, int target){
        int start = 0;
        int end = nums.length-1;
        while(start<end){
            int mid = start + (end-start)/2;
            if(nums[mid] == target){
                return nums[mid];
            }
            if(nums[mid] < target){
                start = mid + 1;
            }else{
                end = mid - 1;
            }
        }
        return nums[start];
    }
}
