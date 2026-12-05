package DSA_BOOTCAMP.Collection.Hashmap.LinkedList;

public class Searchelement {

    public static void main(String[] args) {
        ListNode first= new  ListNode(1);
        ListNode second= new  ListNode(2);
        ListNode third= new  ListNode(3);
        ListNode fourth= new  ListNode(4);
        ListNode fifth= new  ListNode(5);

        first.next=second;
        second.next=third;
        third.next=fourth;
        fourth.next=fifth;

        ListNode head=first;
        boolean found=false;
        int target=3;

        while(head!=null){
            if(head.data==target){
                found=true;
                break;
            }
            head=head.next;
        }

        if (found) {
            System.out.println("Element found");
        } else {
            System.out.println("Element not found");
        }
    }}
