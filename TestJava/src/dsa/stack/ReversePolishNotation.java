package dsa.stack;

import java.util.Objects;
import java.util.Stack;

public class ReversePolishNotation {
    public static void main(String[] args) {
        String[] in = new String[]{"4","13","5","/","+"};
        System.out.println(evalRPN(in));
    }
    public static int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        int result = 0;
        for(String c : tokens){

            switch (c) {
                case "+":
                    result = stack.pop() + stack.pop();
                    stack.push(result);
                    break;
                case "-":
                    result = stack.pop() - stack.pop();
                    stack.push(result);
                    break;
                case "*":
                    result = stack.pop() * stack.pop();
                    stack.push(result);
                    break;
                case "/":
                    result = stack.pop() / stack.pop();
                    stack.push(result);
                    break;
                default:
                    stack.push(Integer.parseInt(c));
            }
        }
        return stack.peek();
    }
}
