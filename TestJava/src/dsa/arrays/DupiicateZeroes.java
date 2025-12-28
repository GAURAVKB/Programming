package dsa.arrays;

import java.util.Arrays;

public class DupiicateZeroes {
    public static void main(String args[]){
        int[] arr = {1,0,2,3,0,4,5,9};

        DupiicateZeroes.duplicateZeros(arr);
    }
    public static void duplicateZeros(int[] arr) {
        for(int i=0;i<arr.length;i++){
            if(arr[i] == 0){
                for(int j = i;j< arr.length-1; j++){
                    arr[j] = arr[j+1];
                }
                arr[arr.length-1] = 0;
            }
        }
        Arrays.stream(arr).forEach(System.out::println);
    }
}
