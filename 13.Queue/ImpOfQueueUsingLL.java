public class ImpOfQueueUsingLL {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static class Queue{
      static Node head=null;
      static Node tail=null;
    //IsEmpty
    public static boolean isEmpty(){
        return head==null &&tail==null;
    }
      //ADD->O(1)
    public static void add(int data){
       Node newNode=new Node(data);
       if(head==null){
        head=tail=newNode;
        return;
       }
        tail.next=newNode;
       tail=newNode;
    }
    //REMOVE->
    public static int remove(){
        if(isEmpty()){
            System.out.println("queue is empty");
            return -1;
        }
        int val=head.data;
        //single element
        if(tail==head){
            tail=head=null;
        }else  head=head.next;
        return val;
       
    }
    //peek->O(1)
    public static int peek(){
        if(isEmpty()){
            System.out.println("queue is empty");
            return -1;
        }
        int front=head.data;
        return front;
    }
    }
    public static void main(String[] args) {
        Queue q=new Queue();
        q.add(0);
        q.add(1);
        q.add(3);
 
        while(!q.isEmpty()){
        System.out.print(q.peek()+" ");
        q.remove();
        } 
    }
}
