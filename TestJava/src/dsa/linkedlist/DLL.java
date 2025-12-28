package dsa.linkedlist;

public class DLL {
    private Node head;

    public void insertFirst(int data){
        Node node = new Node(data);
        if(head==null){
            head = node;
        }else{
            node.next = head;
            head.prev = node;
            head = node;
        }
    }

    public void insertLast(int data){
        Node node = new Node(data);
        Node temp = head;
        if(head == null){
            head = node;
        }else{
            while(temp.next!=null){
                temp = temp.next;
            }
            temp.next = node;
            node.prev = temp;
            node.next = null;
        }
    }

    public void insert(int data, int index){
        Node node = new Node(data);
        Node temp = head;
        Node prevNode = temp;
        for(int i= 1;i<index;i++){
            prevNode = temp;
            temp = temp.next;
        }
        node.next = prevNode.next;
        prevNode.prev = node;
        prevNode.next = node;
        node.prev = prevNode;

    }

    public void deleteFirst(){
        head = head.next;
        head.prev = null;
    }

    public void deleteLast(){
        if(head.next == null){
            head = null;
            head.next = null;
            head.prev = null;
        }else{
            Node temp = head;
            Node prevNode = temp;
            while(temp.next!= null){
                prevNode = temp;
                temp = temp.next;
            }
            prevNode.next = null;
            temp.prev = null;
        }
    }

    public void delete(int index){
        Node temp = head;
        for(int i=1;i<index;i++){
            temp = temp.next;
        }
        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;

    }

    public void display(){
        Node temp = head;
        while(temp!=null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    private class Node{
        private int data;
        Node next;
        Node prev;

        Node(int data){
            this.data = data;
        }
    }
}
