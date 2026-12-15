package Company_interview.PraavegaAi;

public class LinkedListOperations {

    Node head;

    void insertAtStart(int data){
        Node newNode= new Node(data);
        newNode.next=head;
        head=newNode;
    }

    void insertAtEnd(int data){
        Node newNode= new Node(data);

        if(head==null){
            head=newNode;
            return;
        }Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;

    }

    // Display
    void display() {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }


    public static void main(String[] args) {

        LinkedListOperations list = new LinkedListOperations();

        list.head = new Node(5);
        list.head.next = new Node(10);
        list.head.next.next = new Node(20);
        list.head.next.next.next = new Node(30);

        System.out.println("original list");
        list.display();
        // Insert at Start
        list.insertAtStart(1);

        // Insert at End
        list.insertAtEnd(40);

        System.out.println("After Insertion:");
        list.display();
    }
}
