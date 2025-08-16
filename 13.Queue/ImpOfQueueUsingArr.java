
public class ImpOfQueueUsingArr {
    public static class Queue{
        static int arr[];
        static int rear;
        static int size;
        Queue(int n){
           arr=new int[n];
           size=n;
           rear=-1;
        }
        //IsEmpty
    public static boolean isEmpty(){
        return rear==-1;
    }
    //ADD->O(1)
    public static void add(int data){
        if(rear==size-1){
            System.out.print("queue is full");
            return;
        }
        rear=rear+1;
        arr[rear]=data;
    }
    //REMOVE->O(n)
    public static int remove(){
        if(isEmpty()){
            System.out.println("queue is empty");
            return -1;
        }
        int front=arr[0];
        for(int i=0;i<rear;i++){
            arr[i]=arr[i+1];
        }
        rear=rear-1;
        return front;
    }
    //peek->O(1)
    public static int peek(){
        if(isEmpty()){
            System.out.println("queue is empty");
            return -1;
        }
        int front=arr[0];
        return front;
    }
    }
    
    public static void main(String[] args) {
       Queue q=new Queue(5);
       q.add(0);
       q.add(1);
       q.add(3);

       while(!q.isEmpty()){
       System.out.print(q.peek()+" ");
       q.remove();
       }
    }
}