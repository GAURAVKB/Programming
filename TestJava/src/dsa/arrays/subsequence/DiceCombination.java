package dsa.arrays.subsequence;

public class DiceCombination {
    public static void main(String[] args) {
        diceAddition("", 4);
    }

    static void diceAddition(String p, int up){
        if(up == 0){
            System.out.println(p);
            return;
        }
        for(int i=1;i<=up;i++){
            diceAddition(p+i, up-i);
        }
    }
}
