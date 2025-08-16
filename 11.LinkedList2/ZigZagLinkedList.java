public class ZigZagLinkedList {
    public static class  Node {
       int data;
       Node next;
       public Node(int data){
        this.data=data;
        this.next=null;
       }
        
    }
    public static Node head;
    public static Node tail;
     // ADD FIRST--O(1)->CONSTANT TIME
     public void addFirst(int data) {
        // create a new node
        Node newNode = new Node(data);

        if (head == null) { // if LL is empty
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    // ADD LAST--O(1)->CONSTANT TIME
    public void addLast(int data) {
        // create a new node
        Node newNode = new Node(data);

        if (head == null) { // if LL is empty
            head = tail = newNode; // Initialize both head and tail
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    // PRINT LINKEDLIST->O(N)
    public void print() {
        if (head == null) {
            System.out.println("LINKEDLIST IS EMPTY");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public Node getMid(Node head){
        Node slow=head;
        Node fast=head.next;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    public void zigZag(){
     Node midNode=getMid(head);
     
     //reverse 2nd half
     Node curr=midNode.next;
     midNode.next=null;

    Node prev=null;
    Node next;
    while(curr!=null){
        next=curr.next;
        curr.next=prev;
        prev=curr;
        curr=next;
    }
    Node left=head;
    Node right=prev;
    Node nextl;
    Node nextR;
    while(left !=null && right!=null){
        nextl=left.next;
        left.next=right;
        nextR=right.next;
        right.next=nextl;

        left=nextl;
        right=nextR;
    }
    
    }
    public static void main(String[] args) {
        ZigZagLinkedList ll=new ZigZagLinkedList();
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);
        ll.print();
        ll.zigZag();
        ll.print();
    }
}
