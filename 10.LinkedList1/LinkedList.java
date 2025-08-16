
public class  LinkedList{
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
    public static int size;

    //ADD FIRST--O(1)->CONSTANT TIME
    public void addFirst(int data){
        //create a new node
        Node newNode=new Node(data);
        size++;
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
        size++;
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

    //ADD IN THE MIDDLE
    public void add(int idx,int data){
         if(idx==0){
            addFirst(data);
            return;
         }
         int i=0;
         Node newNode=new Node(data);
         size++;
         Node temp=head;
         
         while(i<idx-1){
            temp=temp.next;
            i++;
         }
        
         newNode.next=temp.next;
        temp.next=newNode;
         
    }

    //REMOVE FIRST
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

    //REMOVE LAST
    public int removeLast(){
        if(size==0){
            System.out.println("Empty LL");
           return Integer.MIN_VALUE;
        }else if(size==1){
           int val=head.data;
           head=tail=null;
           size=0;
           return val;
          
        }
        Node prev=head;
        for(int i=0;i<size-2;i++){
            prev=prev.next;
        }
        int val=prev.next.data;
        prev.next=null;
        tail=prev;
        size--;
        return val;
       
    }

    //Iterative search in LL
    public static int itarative(int key){
        Node temp=head;
        int i=0;
        while(temp!=null){
            if(temp.data==key){
                return i;
            }
            temp=temp.next;
            i++;
        }
        return -1;
    }

    //RECURSIVE Search in LL
    public static int helperFun(int key,Node head){
         if(head==null){
            return -1;
         }
         if(head.data==key){
            return 0;
         }
         int idx=helperFun(key,head.next);
         if(idx==-1){
            return -1;
         }
         return idx+1;

    }
    public static int recSearch(int key){
         return helperFun(key,head);
    }

    //Reverse the LL
    public static void reverse(){
        Node prev=null;
        Node curr=tail=head;
        Node next;
        while(curr !=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        head=prev;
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

 //Check if the linkedlist is palindrome or not
  
 //slow fast approach->for find mid in linkedlist
 public Node findMid(Node head){
    Node slow=head;
    Node fast=head;
    while(fast!=null && fast.next!=null){
        slow=slow.next;
        fast=fast.next;

    }
    return slow;
 }
 public boolean isPalindrome(){
    if(head==null && head.next==null){
        return true;
    }
    //1ststep- find mid
    Node midNode=findMid(head);

    //2ns step->reverse 2nd half
    Node prev=null;
    Node curr=midNode;
    Node next;
    while(curr!=null){
        next=curr.next;
        curr.next=prev;
        prev=curr;
        curr=next;
    }
    Node right=prev;
    Node left=head;

    //3rd step->check 1st and 2nd half are equal or not;
    while(right !=null){
        if(left.data!=right.data){
            return false;
        }
        right=right.next;
        left=left.next;
    }
    return true;
 }
 

public static void main(String[] args) {
    LinkedList ll=new LinkedList();
    
    ll.addFirst(1);
    ll.addLast(2);
    ll.addLast(3);
    ll.addLast(2);
    ll.add(4,1);
    ll.add(1, 9 );
    ll.print();
    
    
    
    
    
    
}
    
}