package dsa.binarysearch;

public class TestFindMaxMountain {
    public static void main(String[] args) {
        int nums[] = {0,3,2,1};
        System.out.println(findPeak(nums));
    }

    public static int findPeak(int[] nums){
        if(nums.length == 0){
            return -1;
        } else if ((nums.length == 1)) {
            return nums[0];
        }
        int start = 0;
        int end = nums.length-1;

        while(end>start){
            int mid = start + (end-start)/2;
            if(nums[mid] > nums[mid+1]){
                end = mid;
            }else if(nums[mid] < nums[mid+1]){
                start = mid+1;
            }
        }
        return nums[start];
    }

}
