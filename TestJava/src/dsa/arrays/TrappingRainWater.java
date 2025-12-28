package dsa.arrays;

import java.util.*;

public class TrappingRainWater {
    public static void main(String[] args) {
        int[] height = new int[]{0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(trap(height));
    }

    public static int trap(int[] height) {
        int total = 0;
        int l = 0;
        int r = height.length-1;
        int leftMax = 0;
        int rightMax = 0;

        while(l<r){
            if(height[l] < height[r]){
                if(leftMax < height[l]){
                    leftMax = height[l];
                }else{
                    total+= (leftMax-height[l]);
                }
                l++;
            }else{
                if(rightMax < height[r]){
                    rightMax = height[r];
                }else{
                    total+= rightMax - height[r];
                }
                r--;
            }
        }

        return total;
    }
}
