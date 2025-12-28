package dsa.linkedlist;

public class DDLTest {
    public static void main(String[] args) {
        DLL dll = new DLL();
        dll.insertFirst(2);
        dll.insertFirst(1);
        dll.insertLast(3);
        dll.insert(10,2);
        dll.delete(2);
        dll.display();
    }
}
