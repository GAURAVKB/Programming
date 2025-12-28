package dsa.arrays.subsequence;

import java.util.ArrayList;
import java.util.List;

public class PhoneNumberDial {
    public static void main(String[] args) {
        testNumber(2);
        List<String> ans = printCombination("", "12");
        ans.forEach(System.out::println);
    }

    static void testNumber(int num){
        int start = 'a' + ((num-1)*3);
        int end = 'a' + (num*3) -1;
        for(int i = start;i<=end; i++){
            System.out.println((char) i);
        }
    }

    static List<String> printCombination(String p, String up){
        if(up.isEmpty()){
            //System.out.println(p);
            List<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        List<String> list = new ArrayList<>();
        int num = (int)up.charAt(0) - '0';
        int start = ((num-1)*3);
        int end = (num*3) - 1;
        for(int i = start;i<=end; i++){
            char c = (char)('a' + i);
            list.addAll(printCombination(p+c, up.substring(1)));
        }
        return list;
    }
}
