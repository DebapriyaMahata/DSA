public class GetLargestAndSmllest {
    public static int getLargestAndSmallest(int arr[]){
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
           if(arr[i]>max){
            max=arr[i];
           }
           if(arr[i]<min){
            min=arr[i];
            
           }
        }
        System.out.println(min);
        return max;
    }
    public static void main(String[] args) {
        int arr[]={2,10,1,23,12,6};
        System.out.println(getLargestAndSmallest(arr));
    }
}
