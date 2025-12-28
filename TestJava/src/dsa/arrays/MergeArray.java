package dsa.arrays;

import java.util.Arrays;

public class MergeArray {

    public static void main(String args[]){
        MergeArray mergeArray = new MergeArray();
        mergeArray.merge(new int[]{1,2,3,0,0,0},3,new int[]{2,5,6},3);
    }
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] res = new int[m+n];
        int index = 0;
        int i = 0, j=0;
        while(i<m || j<n){
            if(nums1[i] == 0){
                nums1[i] = Integer.MAX_VALUE;
            }
            if(nums2[j] == 0){
                nums2[j] = Integer.MAX_VALUE;
            }
            if(nums1[i]<nums2[j]){
                res[index++] = nums1[i++];
            }else if(nums1[i] == nums2[j]){
                res[index++] = nums1[i++];
                res[index++] = nums2[j++];
            }else{
                res[index++] = nums2[j++];
            }

        }
        Arrays.stream(res).forEach(System.out::println);
    }
}
