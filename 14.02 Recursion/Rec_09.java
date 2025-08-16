
import java.util.*;

//passing arraylist in argument
public class Rec_09 {
    static ArrayList<Integer> list=new ArrayList<>();
    public static ArrayList<Integer> fun(int arr[],ArrayList<Integer> list,int i,int tar){
        if(i==arr.length)return list;
        if(arr[i]==tar){
            list.add(i);
        }
        return fun(arr, list, i+1, tar);
    }

//passing arrylist in the body of the function

    public static void main(String[] args) {
        int arr[]={1,2,2,2,3,4};
        fun(arr, list, 0, 2);
        System.out.println(list);
    }
}
