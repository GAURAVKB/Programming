package dsa.queue;

public class CircularQueue {
    private int data[];

    private static final int DEFAULT_SIZE = 10;

    int start = 0;
    int end = 0;
    int size = 0;

    public CircularQueue(){
        data = new int[DEFAULT_SIZE];
    }
    public CircularQueue(int value){
        data = new int[value];
    }

    public boolean add(int data){
        if(isFull()){
            System.out.println("Stack is Full");
            return false;
        }
        this.data[end++] = data;
        end = end % this.data.length;
        size++;
        return true;
    }

    public int remove(){
        if(isEmpty()){
            System.out.println("Queue is Empty");
            return -1;
        }
        size--;
        int removed = this.data[start++];
        start = start%data.length;
        return removed;
    }

    public int peek(){
        if(isEmpty()){
            System.out.println("Queue is Empty");
            return -1;
        }
        return data[start];
    }

    public void display(){
        if(size == 0){
            System.out.println("Queue is empty");
            return;
        }
        int i = start;
        do{
            System.out.println(data[i]);
            i++;
            i %= data.length;
        }while(i!=end);
    }
    public boolean isEmpty(){
        return size==0;
    }

    public boolean isFull(){
        return size == data.length;
    }
}
