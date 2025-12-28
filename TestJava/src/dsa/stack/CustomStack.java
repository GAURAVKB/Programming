package dsa.stack;

public class CustomStack {
    private int [] arr;
    private static final int DEFAULT_SIZE = 10;
    int size = 0;

    public CustomStack() {
        arr = new int[DEFAULT_SIZE];
    }

    public CustomStack(int maxSize) {
        arr = new int[maxSize];
    }

    public boolean push(int data){
        if(this.idFull()){
            System.out.println("Stack is Full");
            return false;
        }
        arr[size++] = data;
        return true;
    }

    public int pop(){
        if(this.isEmpty()){
            System.out.println("Stack is Empty");
            return -1;
        }
        size--;
        return arr[size];
    }

    public int peek(){
        if(this.isEmpty()){
            System.out.println("Stack is Empty");
            return -1;
        }
        return arr[size-1];
    }

    public boolean isEmpty(){
        return size==0;
    }

    public boolean idFull(){
        return size == arr.length;
    }
}
