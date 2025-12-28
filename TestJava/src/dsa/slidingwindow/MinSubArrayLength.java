package dsa.slidingwindow;

public class MinSubArrayLength {
    public static void main(String[] args) {
        System.out.println(minSubArrayLen(7, new int[]{2,3,1,2,4,3}));
    }

    public static int minSubArrayLen(int target, int[] nums) {
        int minLength = Integer.MAX_VALUE;
        int l = 0; int r = 0;
        int sum = 0;
        while(r < nums.length){
            sum = sum + nums[r];
            while(sum >= target){
                minLength = Math.min(minLength, r-l+1);
                sum = sum -  nums[l];
                l++;
            }
            r++;
        }
        return minLength;
    }
}
