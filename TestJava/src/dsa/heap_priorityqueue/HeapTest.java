package dsa.heap_priorityqueue;

public class HeapTest {
    public static void main(String[] args) {
        HeapPractice heap = new HeapPractice();
        heap.insert(6);
        heap.insert(4);
        heap.insert(5);
        heap.insert(10);
        heap.insert(7);

        System.out.println(heap.list.toString());
        System.out.println(heap.heapSort());

    }
}
