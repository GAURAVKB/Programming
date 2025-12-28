package dsa.binarysearch;

public class NextGreatestLetter {
	public static void main(String [] args){
		char [] in = {'e','e','e','k','q','q','q','v','v','y'};
		System.out.println(nextGreatestLetter(in
		, 'e'));
	}
	public static char nextGreatestLetter(char[] letters, char target) {
		int start = 0;
		int end = letters.length-1;
		if(target < letters[0]){
			return letters[0];
		} else if(target >= letters[letters.length-1]){
			return letters[0];
		}
		while (end >= start){
			int  mid = start + (end - start)/2;
			if(start < letters.length-1 && letters[start] == letters[start+1]){
				start++;
				continue;
			}else if(end > 0 && letters[end] == letters[end-1]){
				end--;
				continue;
			}
			if(letters[mid] == target){
				return letters[mid + 1];
			}else if(letters[mid] < target){
				start = mid + 1;
			}else{
				end = mid -1;
			}
		}
		return letters[start];
	}
}
