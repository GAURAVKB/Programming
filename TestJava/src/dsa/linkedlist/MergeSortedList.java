package dsa.linkedlist;

public class MergeSortedList {
    public static void main(String[] args) {
        ListNode first = new ListNode(1);
        first.next = new ListNode(2);
        first.next.next = new ListNode(4);

        ListNode second = new ListNode(1);
        second.next = new ListNode(3);
        second.next.next = new ListNode(4);

        System.out.println(merge(first, second));
    }

    public static ListNode merge(ListNode first, ListNode second){
        ListNode ans = new ListNode(0);
        ListNode temp = ans;
        while(first != null && second != null){
            if(first.val <= second.val){
                temp.next = first;
                first = first.next;
            }else{
                temp.next = second;
                second = second.next;
            }
            temp = temp.next;


        }

        temp.next = (first == null) ? second : first;

        return ans.next;
    }
}
