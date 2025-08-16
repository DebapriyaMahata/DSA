public class DoublyLL {
    public class Node {
       int data;
       Node next;
       Node prev;
       public Node(int data){
        this.data=data;
        this.next=null;
        this.prev=null;
       }  
    }
    public static Node head;
    public static Node tail;
    public static int size;
    public void addFirst(int data) {
        // create a new node
        Node newNode = new Node(data);

        if (head == null) { // if LL is empty
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        newNode.prev=null;
        head = newNode;
    }
    
    //ADD LAST--O(1)->CONSTANT TIME
    public void addLast(int data){
        //create a new node
       Node newNode=new Node(data);
       size++;
       if(head==null){//if LL is empty
           head=tail=null;
       }
       newNode.prev=tail;
       tail.next=newNode;
       tail=newNode;
   }
   public int removeFirst(){
    if(size==0){
        System.out.println("Empty LL");
       return Integer.MIN_VALUE;
    }else if(size==1){
       int val=head.data;
       head=tail=null;
       size=0;
       return val;
      
    }
    int val=head.data;
    head=head.next;
    
    size--;
    return val;
   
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
    public static void main(String[] args) {

        DoublyLL ll=new DoublyLL();
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(4);
        ll.print();
    }
}
