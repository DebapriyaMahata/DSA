import java.util.*;
public class ImpQueueUsingTwoStack {
     static class Queue{
        Stack<Integer> s2=new Stack<>();
        Stack<Integer> s1=new Stack<>();
        public  boolean isEmpty(){
            return s1.isEmpty();
        }
        //add
        public  void add(int data){
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
            s1.push(data);
            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
        }
        //Remove
        public int remove(){
            if(isEmpty()){
                System.out.println("queue is empty");
                return -1;
            }
            return s1.pop();
        }
        //peek
        public int peek(){
            if(isEmpty()){
                System.out.println("queue is empty");
                return -1;
            }
            return s1.peek();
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
