import java.util.*;/**
 * pq2
 */
public class pq2 {
    public static int[] twoSum(int arr[],int target){
        int ans[]=new int[2];
        int n=arr.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
          int diff=target-arr[i];
          if(map.containsKey(diff)){
            ans[0]=i;
            ans[1]=map.get(diff);
           return ans;
          }
          map.put(arr[i],i);
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[]={7,2,0,1,5,0};
        int target=9;
        System.out.println(twoSum(arr, target));
    }
}