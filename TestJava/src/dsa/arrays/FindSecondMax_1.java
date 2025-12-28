package dsa.arrays;

public class FindSecondMax_1 {
    public static void main(String[] args) {
        FindSecondMax_1 obj = new FindSecondMax_1();
        int[] arr = {1,2,4,7,3,9};
        System.out.println(obj.findSecondMax(arr));
    }
    public int findSecondMax(int[] arr) {
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max){
                smax = max;
                max = arr[i];
            } else if (arr[i] >smax && arr[i] != max) {
                smax = arr[i];
            }
        }
        return smax;
    }
}
