package DSA_BOOTCAMP.Collection.Hashmap.LinkedList;

import org.w3c.dom.Node;
class ListNode {
    int data;
    ListNode next;

    ListNode(int data) {
        this.data = data;
        this.next = null;
    }
}

public class Linkedisttt{
    public static void main(String[] args) {

        ListNode first = new ListNode(10);
        ListNode second = new ListNode(20);
        ListNode third = new ListNode(30);

        first.next = second;
        second.next = third;

        ListNode head = first;

        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
    }
}
