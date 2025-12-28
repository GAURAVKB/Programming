package dsa.linkedlist;

public class ReverseLinkedList {
    public static void main(String[] args) {
        ListNode node = new ListNode();
        node.val = 1;
        node.next = new ListNode(2);
        node.next.next = new ListNode(3);
        node.next.next.next = new ListNode(4);
        node.next.next.next.next = new ListNode(5);
        System.out.println(ReverseBetween(node, 1, 3));
    }
    public static ListNode reverse(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }
        ListNode prev = null;
        ListNode current = head;
        while(current != null){
            ListNode temp = current.next;
            current.next = prev;
            prev = current;
            current = temp;

        }
        return prev;
    }

    public static ListNode ReverseBetween(ListNode head, int start, int end){
        if(head == null || head.next == null || start == end){
            return head;
        }
        ListNode prev = null;
        ListNode current = head;

        for(int i = 0; i<start; i++){
            prev = current;
            current = current.next;
        }
        ListNode first = prev;
        ListNode second = current;
        prev = null;

        for(int i=0;i<end-start+1; i++){
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        second.next = current;
        if(first == null){
            head = prev;
        }else {
            first.next = prev;
        }

        return head;
    }

}
