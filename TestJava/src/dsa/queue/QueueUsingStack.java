package dsa.queue;

import java.util.Stack;

public class QueueUsingStack {
    Stack<Integer> stack = new Stack<>();
    Stack<Integer> sec = new Stack<>();

    public void push(int value){
        stack.push(value);
    }
    public int pop() {
        while(!stack.isEmpty()){
            sec.push(stack.pop());
        }
        int ans = sec.pop();
        while(!sec.isEmpty()){
            stack.push(sec.pop());
        }
        return ans;
    }

    public int peek() {
        while(!stack.isEmpty()){
            sec.push(stack.pop());
        }
        int ans = sec.peek();
        while(!sec.isEmpty()){
            stack.push(sec.pop());
        }
        return ans;
    }

}
