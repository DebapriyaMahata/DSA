public class LinkedList2 {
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

//DETECT A LOOP CYCLE IN LL
public static boolean isLoopCycle(){
    Node slow=head;
    Node fast=head;
    while(fast.next !=null && fast!=null){
        slow=slow.next;
        fast=fast.next.next;
        if(slow==fast){
            return true;
        }
    }
    return false;
}

//remove aloop cycle form a LL
public static void removeLoopCycle(){
    //1st step-detect the loop cycle
    Node slow=head;
    Node fast=head;
    boolean cycle=false;
    while(fast.next !=null && fast!=null){
        slow=slow.next;
        fast=fast.next.next;
        if(slow==fast){
            cycle=true;
            break;
        }
    }
    //2nd step-Find meeting point
    slow=head;
    Node prev=null;
    while(slow!=fast){
        prev=fast;
        slow=slow.next;
        fast=fast.next;
    }
    //3rd step-remove cycle,last.next=null;
    prev.next=null;
    
}
public static void main(String[] args) {
    
   head=new Node(0);
   Node temp=new Node(1);
   head.next=temp;
   head.next.next=new Node(2);
   head.next.next=new Node(3);
   head.next.next.next=temp;
   System.out.println(isLoopCycle());
   removeLoopCycle();
   System.out.println(isLoopCycle());

}
    
}