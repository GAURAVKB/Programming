package dsa.queue;

public class QueueTest {
    public static void main(String[] args) throws Exception {
        CustomQueue customQueue = new CustomQueue();
        customQueue.add(1);
        customQueue.add(2);
        System.out.println(customQueue.peek());
//        System.out.println(customQueue.remove());
//        System.out.println(customQueue.peek());
//        System.out.println(customQueue.remove());
//        System.out.println(customQueue.remove());
        customQueue.display();
    }
}
