package dsa.stack;

import java.util.Stack;

public class BaseBallGame {
    public static void main(String[] args) {
        String [] in = new String[]{"5","-2","4","C","D","9","+","+"};
        System.out.println(calPoints(in));
    }
    public static int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<Integer>();
        for(String str : operations){
            if(str == "C"){
                stack.pop();
            }else if(str == "D"){
                stack.push(stack.peek()*2);
            }else if(str == "+"){
                int val = stack.pop();
                int pre = stack.peek();
                int res = pre + val;
                stack.push(val);
                stack.push(res);
            }else{
                stack.push(Integer.parseInt(str));
            }
        }
        int result = 0;
        for(int num : stack){
            result+=num;
        }
        return result;
    }
}
