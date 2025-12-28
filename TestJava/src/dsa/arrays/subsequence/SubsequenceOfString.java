package dsa.arrays.subsequence;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubsequenceOfString {
    public static void main(String args[]){
        //subSequence("", "abc");
        //subSequenceArray(new ArrayList(),new ArrayList(Arrays.asList(1,2,3)));
        //subSequenceIterative("abc");
        subSequenceIterativeDuplicate("abb");
    }

    public static void subSequence(String p, String up){
        if(up.isEmpty()){
            System.out.println(p + " ");
            return;
        }
        char ch = up.charAt(0);

        subSequence(p+ch, up.substring(1));
        subSequence(p, up.substring(1));
    }
    public static void subSequenceArray(ArrayList p, ArrayList up){
        if(up.isEmpty()){
            System.out.println(p.toString() + "     ");
            return;
        }
        int num = (int) up.get(0);

        ArrayList<Integer> list = new ArrayList<>(p);
        list.add(num);
        subSequenceArray(list, new ArrayList<> (up.subList(1, up.size())));

        subSequenceArray(p, new ArrayList<> (up.subList(1, up.size())));
    }

    public static void subSequenceIterative(String input){
        List<String> res = new ArrayList<>();
        res.add("");
        char[] chars = input.toCharArray();
        for(char c : chars){
            List<String> newSubSeq = new ArrayList<>();
            for(String s : res){
                newSubSeq.add(s+c);
            }
            res.addAll(newSubSeq);
        }
        System.out.println(res.toString());
    }

    public static void subSequenceIterativeDuplicate(String input){
        List<String> res = new ArrayList<>();
        res.add("");
        char[] chars = input.toCharArray();
        char dupliacteChar = 0;
        boolean duplicateflag = false;
        for(char c : chars){
            if(c == dupliacteChar){
                duplicateflag = true;
            }
            dupliacteChar = c;
            List<String> newSubSeq = new ArrayList<>();
            if(duplicateflag){
                for(int i = res.size()/2; i< res.size(); i++){
                    newSubSeq.add(res.get(i)+c);
                }
            }else {
                for (String s : res) {
                    newSubSeq.add(s + c);
                }
            }
            res.addAll(newSubSeq);
        }
        System.out.println(res.toString());
    }
}
