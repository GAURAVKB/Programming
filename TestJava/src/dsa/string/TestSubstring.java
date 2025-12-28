package dsa.string;

public class TestSubstring {
    public static void main(String args []){
        System.out.println("test");
        System.out.println(musicalChair("YBLCPUXGJMACPBXFHZXFMFQSZEECVJLL",3));//DEAB, BDE, BD,
    }

    static String musicalChair(String S, long N) {

        while (S.length() > 1) {
            if (S.length() > N) {
                S = S.substring((int) (N)) + S.substring(0, (int) N-1);
            } else {
                int indexToRemove = (int) (N % (S.length()));
                if(indexToRemove > 0) {
                    S = S.substring(indexToRemove) + S.substring(0, indexToRemove - 1);
                }else{
                    S = S.substring(0,(int) N-1);
                }
            }
        }
        return S;

    }
}
