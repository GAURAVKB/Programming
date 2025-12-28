package dsa.stack;

import java.util.Arrays;
import java.util.Stack;

public class LargestRectangularArea {
    public static void main(String[] args) {
        int [] in = new int[]{3,6,5,7,4,8,1,0};
        System.out.println(largestRectangleArea(in));
    }

    public static int largestRectangleArea(int[] heights) {
        if(heights.length == 0){
            return 0;
        }
        int [] leftMin = new int[heights.length];
        int [] rightMin = new int[heights.length];
        int max = 0;
        Stack<Integer> stack = new Stack<>();
        for(int i = 0;i< heights.length; i++){
            while(!stack.isEmpty() && heights[i] <= heights[stack.peek()]){
                stack.pop();
            }
            if(stack.isEmpty()){
                leftMin[i] = 0;
            }else{
                leftMin[i] = stack.peek()+1;
            }

            stack.push(i);
        }
        stack = new Stack<>();
        for(int i = heights.length-1; i>-1; i--){
            int indexPrev = heights.length-1;
            while(!stack.isEmpty() && heights[i] <= heights[stack.peek()]){
                stack.pop();
            }
            if(stack.isEmpty()){
                rightMin[i] = heights.length-1;
            }else {
                rightMin[i] = stack.peek() - 1;
            }

            stack.push(i);
        }

        for(int i = 0; i< heights.length ;i++){
            max = Math.max(heights[i] * (rightMin[i] - leftMin[i] + 1), max);
        }
        return max;
    }

    //bruteforce
    /*public static int largestRectangleArea(int[] heights) {
        if(heights.length == 0){
            return 0;
        }
        int max = 0;
        for(int i = 0;i< heights.length; i++){
            max = Math.max(heights[i], max);
            int count = 1;
            int min = heights[i];
            for(int j = i-1;j > -1; j--){
                min = Math.min(heights[j],min);
                count++;
                max = Math.max(min*count, max);
            }
            System.out.println(max);
        }
        return max;
    }*/

}
