package dsa.linkedlist;

public class LLTest {
    public static void main(String[] args) {
        LL ll = new LL();
        ll.insertFirst(2);
        //ll.display();

        ll.insertLast(3);
        //ll.display();
        ll.insertFirst(1);
        ll.insertLast(4);
        ll.insertAt(5,3);
        ll.display();

        System.out.println();

        ll.deleteLast();
        ll.display();

    }
}
