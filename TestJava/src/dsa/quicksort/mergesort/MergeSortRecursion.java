package dsa.quicksort.mergesort;

import java.util.Arrays;

public class MergeSortRecursion {
    public static void main(String [] args){
        int [] arr = {5,4,3,2,1};
        MergeSortRecursion mergeSortRecursion = new MergeSortRecursion();
        System.out.println(Arrays.toString(mergeSortRecursion.mergeSort(arr)));
    }

    int  [] mergeSort(int [] arr){
        if(arr.length == 1){
            return arr;
        }
        int mid = arr.length/2;
        int [] left = mergeSort(Arrays.copyOfRange(arr,0, mid));
        int [] right = mergeSort(Arrays.copyOfRange(arr,mid, arr.length));

        return merge(left, right);

        //return arr;
    }

    private int[] merge(int[] left, int[] right) {
        int i = 0;
        int j = 0;
        int index = 0;
        int [] newArr = new int[left.length+right.length];
        while(i<left.length && j<right.length){
            if(left[i] < right[j]){
                newArr[index] = left[i];
                i++;
            }else{
                newArr[index] = right[j];
                j++;
            }
            index++;
        }
        while(i< left.length){
            newArr[index] = left[i];
            i++;
            index++;
        }
        while(j<right.length){
            newArr[index] = right[j];
            j++;
            index++;
        }
        return newArr;
    }
}
