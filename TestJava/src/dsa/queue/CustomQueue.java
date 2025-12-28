package dsa.queue;

public class CustomQueue {
    private int[] arr;
    private static final int DEFAULTSIZE = 10;

    int size = 0;

    public CustomQueue() {
        arr = new int[DEFAULTSIZE];
    }
    public CustomQueue(int maxSize) {
        arr = new int[maxSize];
    }

    public void add(int data){
        if(isFull()){
            System.out.println("Queue is full");
            return;
        }
        arr[size++] = data;
    }

    public int remove(){
        if(isEmpty()){
            System.out.println("Queue is already empty");
        }
        int elementRemoved = arr[0];
        for(int i=0; i<arr.length-1;i++){
            arr[i] = arr[i+1];
        }
        size--;
        return elementRemoved;
    }

    public int peek() throws Exception{
        if (isEmpty()){
            throw new Exception("Queue is Empty");
        }
        return arr[0];
    }

    public void display(){
        for(int i=0; i<size; i++){
            System.out.println(arr[i]);
        }
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public boolean isFull(){
        return size == arr.length;
    }

}
