public class KadansAlgo {
    public static void kadanseAlgorithm(int arr[]){
       int cs=0;
       int ms=Integer.MIN_VALUE;
       for(int i=0;i<arr.length;i++){
        cs+=arr[i];
        ms=Math.max(cs,ms);
        if(cs<0){
            cs=0;
        }
       }
       System.out.println(ms);
    }
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10};
       kadanseAlgorithm(arr);
    }
}
