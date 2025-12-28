package dsa.linkedlist;

public class RemoveDuplicate {

    public static void main(String[] args) {
        ListNode node = new ListNode();
        node.val = 1;
        node.next = new ListNode(1);
        node.next.next = new ListNode(2);
        System.out.println(deleteDuplicates(node));
    }
    public static ListNode deleteDuplicates(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }
        ListNode temp = head;
        ListNode prev = temp;
        temp = temp.next;
        while(temp!=null){
            if(prev == temp){
                prev.next = temp.next;
                temp = temp.next;
            }else{
                prev = prev.next;
                temp = temp.next;
            }
        }
        return head;
    }

}
