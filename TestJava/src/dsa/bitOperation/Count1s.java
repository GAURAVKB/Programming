package dsa.bitOperation;

public class Count1s {
	public static void main(String args[]){
		int num = 11;
		System.out.println(hammingWeight(11));

	}
	public static int hammingWeight(int n) {
		int count = 0;
		while(n>0){
			int last = n & 1;
			if(last == 1){
				count++;
			}
			n = n >> 1;
		}
		return count;
	}
}
