package dsa.binarysearch;

public class FindMaxInMountain {
	public static void main(String[] args) {
		int nums[] = {0,3,2,1};
		System.out.println(findMaxInMountain(nums));
		//System.out.println(validMountainArray(nums));
	}

	public static boolean validMountainArray(int[] arr) {
		int max = findMaxInMountain(arr);
		System.out.println(max);
		if(arr.length < 3 || max == -1 || max == arr[arr.length-1]){
			return false;
		}
		for(int i=0;i<max;i++){
			if(arr[i] >= arr[i+1]){
				return false;
			}
		}
		for(int i=max+1;i<arr.length-1;i++){
			if( arr[i] <= arr[i+1]){
				return false;
			}
		}
		return true;
	}

	public static int findMaxInMountain(int[] nums) {
		int start = 0;
		int end = nums.length - 1;
		while (start < end) {
			int mid = start + (end - start) / 2;
			if(nums[mid] == nums[mid + 1])
				return -1;
			if (nums[mid] > nums[mid + 1]) {
				end = mid;
			}else if(nums[mid] < nums[mid + 1]){
				start = mid + 1;
			}
		}
		return start;
	}
//	public static int findMaxInMountain(int[] nums) {
//		int start = 0;
//		int end = nums.length - 1;
//		while (start < end) {
//			int mid = start + (end - start) / 2;
//			if (nums[mid] > nums[mid + 1]) {
//				end = end -1;
//			}else if(nums[mid] < nums[mid + 1]){
//				start = start + 1;
//			}
//		}
//		return nums[start];
//	}
}
