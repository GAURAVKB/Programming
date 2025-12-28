package dsa.binarysearch;

public class FindPivotFromRotatedArray {
	public static void main(String args[]){
		int [] arr = {10,12, 13,3,4,6,7,8,9};
		/*int start = 0;
		int end = arr.length;
		while (end >= start){
			int mid = start + (end-start)/2;
			if(arr[mid] > arr[mid + 1]){
				System.out.println(arr[mid]);
				return;
			}
			if(arr[mid] > arr[start]){
				start = mid + 1;
			}else if(arr[mid] < arr[start]){
				end = mid - 1;
			}
		}*/

		System.out.println(findMin(arr));
	}

	public static int findMin(int[] nums) {
		int start = 0;
		int end = nums.length-1;
		if(nums[start] <= nums[end]){
			return nums[start];
		}
		while(start<=end){
			int mid = start + (end - start)/2;
			if(nums[mid] > nums[mid+1]){
				return nums[mid+1];
			}
			if(nums[start] < nums[mid]){
				start = mid + 1;
			}else if(nums[end] > nums[mid]){
				end = mid;
			}
		}
		return nums[start];
	}
}
