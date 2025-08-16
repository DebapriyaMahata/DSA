import java.util.*;

public class LargestSubArrayWithSumO {

    public static void main(String[] args) {
        int arr[]={-1,1,-1,1};
        HashMap<Integer,Integer> map=new HashMap<>();
        
        int sum=0;
        int len=0;
        for(int j=0;j<arr.length;j++){
            sum+=arr[j];
            if(map.containsKey(sum)){
                len=Math.max(len,j-map.get(sum));
            }else{
                map.put(sum, j);
            }
        }
        System.out.println("largest subarray with sum as 0=>"+len);
    }
    
}