import java.util.*;
public class InsertInHeap {
    static class  Heap {
       ArrayList<Integer> list=new ArrayList<>();
        
       void add(int data){
       list.add(data);

        int x=list.size()-1;
        int par=(x-1)/2;

        while(list.get(x)<list.get(par)){
            int temp=list.get(x);
            list.set(x,list.get(par));
            list.set(par,temp);

            x=par;
            par=(x-1)/2;
        }
       }
       int peek(){
        return list.get(0);

       }
       void heapify(int i){
        int left=2*i+1;
        int right=2*i+2;
        int minIndx=i;

        if(left<list.size() && list.get(left)<list.get(minIndx)){
            minIndx=left;
        }
        if(right<list.size() && list.get(right)<list.get(minIndx)){
            minIndx=right;
        }
        if(i!=minIndx){
           int temp = list.get(i);
                list.set(i, list.get(minIndx));
                list.set(minIndx, temp);

            heapify(minIndx);
        }
       }

       int remove(){
        int data=list.get(0);
        //swap
       int temp = list.get(0);
            list.set(0, list.get(list.size() - 1));
            list.set(list.size() - 1, temp);

        //remove last element
        list.remove(list.size()-1);

        //
        heapify(0);
        return data;

       }
       boolean isEmpty(){
        return (list.size()==0);
       }
    }
    public static void main(String[] args) {
        Heap h=new Heap();
        h.add(5);
        h.add(3);
        h.add(9);
        h.add(1);

        while(!h.isEmpty()){
          System.out.println(h.remove());
        }
    }
}
