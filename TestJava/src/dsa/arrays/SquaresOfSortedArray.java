package dsa.arrays;

import java.util.Arrays;

public class SquaresOfSortedArray {
    static int [] nums = {-4,-1,0,3,10};
    public static void main(String args[]){
        int i = 0,j=nums.length-1;
        while(i!=j){
            if(Math.abs(nums[i]) > Math.abs(nums[j])){
                SquaresOfSortedArray.swap(nums, i, j);
                j--;
                //i++;
            }else{
                i++;
            }
        }
        Arrays.stream(nums).map(x->x*x).forEach(System.out::println);
    }

    public static int[] swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        return arr;
    }
}
