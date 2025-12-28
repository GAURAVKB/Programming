package dsa.slidingwindow;

import java.util.Arrays;

public class MaxFromDeckCard {
    public static void main(String[] args) {
        System.out.println(maxCountFromDeck(new int[]{6,2,3,4,7,2,1,7,1}));
    }
    //find the max sum from deck of cards where we can
    // either pick from start ot end and total 4 cards at once
    public static int maxCountFromDeck(int [] cards){
        if(cards.length < 4){
            return Arrays.stream(cards).sum();
        }
        int r = cards.length-1;
        int l = 3;
        int maxSum = 0;
        for(int i=0;i<4;i++){
            maxSum+=cards[i];
        }
        int sum = maxSum;
        while(l>-1){
            sum = sum - cards[l--] + cards[r--];
            if ((sum > maxSum)){
                maxSum = sum;
            }
        }
        return maxSum;
    }
}
