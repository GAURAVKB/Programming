package test;

public class LinkedList {
    Node head;

    public void addFirst(int data){
        Node node = new Node();
        node.data = data;
        node.next = head;
        head = node;
    }

    public void addLast(int data){
        Node node = new Node();
        node.data = data;
        node.next = null;
        Node first = head;
        while(head.next!=null){
            head = head.next;
        }
        head.next = node;
        head = first;
    }

    public void printLinkedList(Node node){
        while(node.next!=null){
            System.out.println(node.data);
            node  = node.next;
        }
        System.out.println(node.data);
    }

    public void delete(int key){
        Node temp = head;
        if(temp.data == key ) {
            head = head.next;
            return;
        }
        while(temp.next!=null){
            if(temp.next.data == key){
                temp.next = temp.next.next;
                return;
            }
            temp = temp.next;
        }
    }
}
