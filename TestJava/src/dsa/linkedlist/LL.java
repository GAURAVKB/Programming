package dsa.linkedlist;

public class LL {
    public Node head;

    public void insertFirst(int data){
        Node node = new Node(data);
        node.next = head;
        head = node;
    }

    public void insertLast(int data){
        Node node = new Node(data);
        Node temp = head;
        if(head == null){
            head = node;
        }else {
            while(temp.next!=null){
                temp = temp.next;
            }
            temp.next = node;
        }
    }

    public void insertAt(int data, int index){
        Node node = new Node(data);
        Node temp = head;
        for(int i=1;i<index;i++){
            temp = temp.next;
        }
        node.next = temp.next;
        temp.next = node;
    }

    public void deleteFirst(){
        head = head.next;
    }
    public void deleteLast(){
        Node temp = head;
        if(head == null){
            return;
        }
        int size = 0;
        while(temp!=null){
            temp = temp.next;
            size++;
        }
        Node node = head;
        for(int i=1;i<size-1;i++){
            node = node.next;
        }
        node.next = null;
    }

    public int get(int index){
        Node node = head;
        for(int i=1;i< index;i++){
            node = node.next;
        }
        return node.value;
    }

    public void display(){
        Node temp = head;
        while(temp!=null){
            System.out.println(temp.value);
            temp = temp.next;
        }
    }

    public class Node{
        private int value;
        Node next;
        Node(int data){
            this.value = data;
            this.next = null;
        }
    }
}
