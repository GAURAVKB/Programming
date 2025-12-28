package dsa.arrays;

public class Histogram {
    public static void main(String[] args) {
        System.out.println(findMaxrectangle(new int[]{2,1,5,6,2,3}));
    }
    static int findMaxrectangle(int[] arr){
        int max = 0;
        for(int i = 0; i < arr.length; i++){
            int first = 0;
            int second = 0;
            for(int j = i; j>-1 ;j--){
                if(arr[i] <= arr[j]){
                    first+=arr[i];
                }else{
                    break;
                }
            }
            for(int j = i+1; j < arr.length ;j++){
                if(arr[i] <= arr[j]){
                    second+=arr[i];
                }else{
                    break;
                }
            }
            max = Math.max(max, first+second);
        }
        return max;
    }
}
