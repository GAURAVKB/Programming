package dsa.queue;

public class CircularQueueTest {
    public static void main(String[] args) {
        CircularQueue circularQueue = new CircularQueue(3);
        circularQueue.add(1);
        circularQueue.add(2);
        circularQueue.add(3);
        circularQueue.add(4);
        circularQueue.add(5);
        System.out.println(circularQueue.peek());
        circularQueue.display();
        System.out.println(circularQueue.remove());
        circularQueue.display();

    }
}
