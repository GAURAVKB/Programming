package dsa.arrays;

import java.util.Arrays;

/*Input: numbers = [2,7,11,15], target = 9
Output: [1,2]
Explanation: The sum of 2 and 7 is 9. Therefore, index1 = 1, index2 = 2. We return [1, 2].*/
public class TwoSum {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{5, 25, 50}, 75)));
    }
    public static int[] twoSum(int[] numbers, int target) {
        int i = 0;
        int j = numbers.length-1;
        while(i<j){
            if(numbers[i]+numbers[j] == target){
                return new int[]{i+1, j+1};
            }else if(numbers[i]+numbers[j] < target){
                i++;
            }else{
                j--;
            }
        }
        return new int[0];
    }
}
