package dsa.arrays;

import com.sun.source.doctree.SeeTree;

import java.util.*;

public class Sum3 {
    public static void main(String[] args) {
        int [] in = new int[]{-1,0,1,2,-1,-4};
        System.out.println(threeSum(in));
    }

    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        for(int i = 0;i< nums.length; i++){
            int l = i+1;
            int r = nums.length-1;
            while(l<r){
                int sum = nums[i]+nums[l]+nums[r];
                if(sum == 0){
                    List<Integer> list = Arrays.asList(nums[i], nums[l], nums[r]);
                    res.add(list);
                    break;
                }else if(sum<0){
                    l++;
                }else{
                    r--;
                }
            }
        }
        return res;
    }
}
