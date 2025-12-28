package dsa.cyclicsort;

public class Findfirstpositivemissing {
	public static void main(String args[]){
		int [] arr = new int[]{3,4,-1,1};
		int num = findNumber(arr);
		System.out.println("num = "+num);

	}
	public static int findNumber(int [] arr){
		int i=0;

		while(i<arr.length){
			if(arr[i] <=0 || arr[i] > arr.length-1){
				i++;
				continue;
			}
			if(arr[i] != i+1){
				swap(arr, i, arr[i]-1);
			}else{
				i++;
			}
		}
		for(int j=0;j< arr.length;j++){
			if(arr[j]!=j+1){
				return j+1;
			}
		}
		return arr[arr.length-1]+1;
	}
	public static int[] swap(int[] arr, int i, int j){
		int temp = arr[i];
		arr[i] = arr[j];
		arr[j] = temp;
		return arr;
	}
}
