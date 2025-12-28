import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hello world!");
//        Parent p = new Child();
//        System.out.println(p.i);
        String res = longestCommonPrefix(new String[]{"aaa","aa","aaa"});
        System.out.println(res);

        //

    }

    public static String longestCommonPrefix(String[] strs) {
        String common = strs[0];
        int index = 0;
        for(String s : strs){
            for(Character c : s.toCharArray()){
                if(index <= s.length()-1 && common.length()>0) {
                    if (c == common.charAt(index)) {
                        index++;
                    } else {
                        common = common.substring(0, index);
                        index = 0;
                        break;
                    }
                }
            }
            index = 0;
        }
        return common;

    }
}

class Parent{
    int i=10;
}
class Child extends Parent{
    int i=20;
}