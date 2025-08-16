import java.util.*;
public class InterleaveTwoHalvesOfQueue {
    public static void interleave(Queue<Integer> q){
        int size=q.size();
        Queue<Integer> firstHalve=new ArrayDeque<>();
        for(int i=0;i<size/2;i++){
            firstHalve.add(q.remove());
        }
        while(!firstHalve.isEmpty()){
            q.add(firstHalve.remove());
            q.add(q.remove());
        }
    }
    public static void main(String[] args) {
       Queue<Integer> q=new ArrayDeque<>();
       q.add(1);
       q.add(2);
       q.add(3);
       q.add(4);
       q.add(5);
       q.add(6);
       q.add(7);
       q.add(8);
       q.add(9);
       q.add(10);
       interleave(q);
       while(!q.isEmpty()){
        System.out.print(q.peek()+" ");
        q.remove();
       }
    }
}
