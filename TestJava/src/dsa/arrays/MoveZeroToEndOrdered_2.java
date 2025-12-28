package dsa.arrays;

public class MoveZeroToEndOrdered_2 {
    public static void main(String[] args) {
        MoveZeroToEndOrdered_2 obj = new MoveZeroToEndOrdered_2();
        int[] arr = {1,0,0,5,3,0,9};//expected {1,5,3,9,0,0,0}
        arr = obj.moveZeroToEnd(arr);
        for (int val : arr) {
            System.out.print(val + " ");
        }
    }
    public int[] moveZeroToEnd(int[] arr) {
        if(arr.length==1){
            return arr;
        }
        int fst = 0;
        int snd = 0;
        while(snd<arr.length){
            if (arr[snd] != 0) {
                int temp = arr[snd];
                arr[snd] = arr[fst];
                arr[fst] = temp;
                fst++;
            }
            snd++;
        }
        return arr;
    }
}
