package test;

public class TestNextToMountain {
    public static void main(String[] args) {
        Integer[] arr = new Integer[]{
                1,4,5,6,3,2
        };
        int start = 0;
        int end = arr.length-1;
        while(end>start){
            int mid = start + (end-start)/2;
            if(arr[mid] > arr[mid+1]){
                end = mid;
            }else if(arr[mid] < arr[mid+1]){
                start = mid+1;
            }
        }
        System.out.println(start);
    }
}
