import java.util.*;
public class Q1 {
    public static boolean duplicateNum(int arr[]){
        for (int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    return true;
                }
            }
        }
        return false;
    }
    public  static boolean containsDuplicate(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<arr.length; i++) {
        if(set.contains(arr[i])) {
        return true;
        } else {
        set.add(arr[i]);
        }
        }
        return false;
    }
        
    public static void main(String[] args) {
        int arr[]={1,2,3,1};
        System.out.println(duplicateNum(arr));
        System.out.println(containsDuplicate(arr));
        
    }
}
