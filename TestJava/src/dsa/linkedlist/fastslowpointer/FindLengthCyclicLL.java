package dsa.linkedlist.fastslowpointer;

import dsa.linkedlist.LL;

public class FindLengthCyclicLL {
    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        // Loop from 5 to 2
        //head.next.next.next.next.next = head.next;
        //System.out.println(countNodesinLoop(head));

        //System.out.println(findCyclicNode(head).val);

        //System.out.println(happyNumber(12));

        System.out.println(reverseBetween(head,2,4));
    }

    public static ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || head.next == null || left == right) {
            return head;
        }

        ListNode prev = null;
        ListNode current = head;

        for (int i = 1; i < left; i++) {
            prev = current;
            current = current.next;
        }

        ListNode first = prev;
        ListNode second = current;

        ListNode next = null;
        prev = null;
        for (int i = 0; i <= right - left; i++) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        // Connect the reversed part back to the list
        if (first != null) {
            first.next = prev;       // prev is now the new head of the reversed sublist
        } else {
            head = prev;             // If reversing from the head, update head
        }

        second.next = current;       // Connect end of reversed sublist to the rest

        return head;
    }

    private static int countNodesinLoop(ListNode head) {
        ListNode f = head;
        ListNode s = head;
        int length = 0;
        while(f!=null && f.next!=null){
            f = f.next.next;
            s = s.next;
            if(s == f){
                do{
                    f = f.next;
                    length++;
                }
                while(s != f);
                return length;
            }
        }
        return length;
    }

    private static ListNode findCyclicNode(ListNode head) {
        int length = countNodesinLoop(head);
        ListNode f = head;
        ListNode s = head;
        while(length>0){
            f = f.next;
            length--;
        }
        while(f!=s){
            f = f.next;
            s = s.next;
        }
        return f;
    }

    static boolean happyNumber(int num){
        int slow = num;
        int fast = num;

        do{
            slow = findSquare(slow);
            fast = findSquare(findSquare(fast));
        }while(slow!=fast);
        if(slow == 1){
            return true;
        }
        return false;
    }

    static int findSquare(int num){
        int res = 0;
        while(num>0){
            res += (num%10)*(num%10);
            num = num/10;
        }
        return res;
    }

}



class ListNode {
    int val;
    ListNode next;

    ListNode(int x) {
        val = x;
        next = null;
    }
    ListNode() {};
}
