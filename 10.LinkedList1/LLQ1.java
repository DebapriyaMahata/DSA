public class LLQ1{
    public static class Node{
        int data;
        Node next;
        public Node(int data){
         this.data=data;
         this.next=null;
        }
    }
    public static Node head;
    public static Node tail;
    
 //ADD FIRST--O(1)->CONSTANT TIME
 public void addFirst(int data){
    //create a new node
    Node newNode=new Node(data);
    
    if(head==null){//if LL is empty
        head = tail= newNode;
        return;
    }
    newNode.next=head;
    head=newNode;

} 
//ADD LAST--O(1)->CONSTANT TIME
public void addLast(int data){
    //create a new node
   Node newNode=new Node(data);
   
   if(head==null){//if LL is empty
       head=tail=null;
   }
   tail.next=newNode;
   tail=newNode;
}
 //PRINT LINKEDLIST->O(N)
 public void print(){
    if(head==null){
        System.out.println("LINKEDlIST IS EMPTY");
        return;
     }
    Node temp=head;
    while(temp!=null){
       
        System.out.print(temp.data+" -> ");
        temp=temp.next;
    }
System.out.println(" null");
}


//FIND AND REMOVE NTH NODE FROM END
 public void deleteNthNodeFromEnd(int n){
    //calculate size;
    int size=0;
    Node temp=head;
    while(temp!=null){
        size++;
        temp=temp.next;
    }
    if(size==n){
        head=head.next;
        return;
    }
    int i=1;
    int toIdx=size-n;
    Node prev=head;
    while(i<toIdx){
       prev=prev.next;
       i++;
    }
    prev.next=prev.next.next;
 return;
 }
 
 public static void main(String[] args) {
    LLQ1 ll=new LLQ1();
      ll.addFirst(1);
      ll.addLast(2);
      ll.addLast(3);
      ll.addLast(4);
      ll.print();
      ll.deleteNthNodeFromEnd(4);
      ll.print();


}

    


}
