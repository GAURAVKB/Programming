package dsa.binarysearch;

public class FindLastAndFirstIndexOfNumber {
    public static void main(String[] args) {
        int[] nums = {1,4,6,7,7,8,8,10};
        for (int firstAndLastIndex : findFirstAndLastIndex(nums, 8)) {
            System.out.println(firstAndLastIndex);
        }

    }
    static int[] findFirstAndLastIndex(int[] nums, int target){
        int[] ans = {-1,-1};
        int start = 0;
        int end = nums.length - 1;
        int index = 0;

        while(start <= end){
            int mid = start + (end - start)/2;
            if(nums[mid] > target){
                end = end-1;
            }else if(nums[mid] < target){
                start = start +1;
            }else{
                index = mid;
                break;
            }
        }
        ans[0] = index;
        ans[1] = index;
        int i = index, j= index;
        while(nums[i] == target || nums[j] == target){
            if(nums[i] == target){
                ans[0] = i;
                i--;
            } else if (nums[j] == target) {
                ans[1] = j;
                j++;
            }
        }

        return ans;
    }
}
