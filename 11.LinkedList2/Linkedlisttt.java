public class Linkedlisttt {
    public class Node {
        int data;
        Node next;
        public Node(int data) {
            this.data = data;
            this.next = null;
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

    // MERGE SORT
    public static Node getMid(Node head) {
        Node slow = head;
        Node fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    private Node merge(Node head1, Node head2) {
        Node mergeLL = new Node(-1);
        Node temp = mergeLL;
        while (head1 != null && head2 != null) {
            if (head1.data < head2.data) {
                temp.next = head1;
                head1 = head1.next;
            } else {
                temp.next = head2;
                head2 = head2.next;
            }
            temp = temp.next;
        }
        while (head1 != null) {
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }
        while (head2 != null) {
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }
        return mergeLL.next;
    }

    public Node mergeSort(Node head) {
        if(head==null||head.next==null){
            return head;
        }
        Node midNode=getMid(head);
        Node right=midNode.next;
        midNode.next=null;
        Node newLeft=mergeSort(head);
        Node newRIGHT=mergeSort(right);
        return  merge(newLeft, newRIGHT);
    }
        
       

    public static void main(String[] args) {
        Linkedlisttt ll = new Linkedlisttt();
        ll.addFirst(3);
        ll.addFirst(1);
        ll.addLast(2);
        ll.addLast(4);
        ll.addLast(0);
        ll.print();
        ll.head = ll.mergeSort(ll.head);
        ll.print();
    }
}
