
package DSA_BOOTCAMP.Collection.Hashmap.LinkedList;

class listNode {
    int data;
    ListNode next;

    public listNode(int data) {
        this.data = data;
        this.next = null;
    }
}

public class TraveseElement {
    public static void main(String[] args) {

        ListNode first = new ListNode(10);
        ListNode second = new ListNode(20);
        ListNode third = new ListNode(30);

        first.next = second;
        second.next = third;

        ListNode head = first;

        int count = 0;
        ListNode temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        System.out.println("Number of nodes: " + count);
    }
}
