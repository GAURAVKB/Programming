package dsa.slidingwindow;

public class LargestSubstring {
    public static void main(String[] args) {
        System.out.println(findLargestSubstring(new int[]{2,5,1,7,10}, 14));
    }
    //find max number of continuous subarray with sum within k
    private static int findLargestSubstring(int[] nums, int k) {
        int l=0,r=0, sum=0, maxlength = 0;
        while(r<nums.length){
            sum = sum+nums[r];
            if(sum<=k){
                int length = r-l+1;
                if(length>maxlength){
                    maxlength = length;
                }
                r++;
            }else{
                sum = sum - nums[l] - nums[r];
                l++;
            }
        }
        return maxlength;
    }
}
