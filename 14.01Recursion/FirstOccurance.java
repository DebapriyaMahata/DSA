public class FirstOccurance {
   public static int firstOccur(int arr[],int target,int i){
    if(i==arr.length){
        return -1;
    }
       if(arr[i]==target){
        return i;
       }
       return firstOccur(arr, target, i+1);

   }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6};
        int target=5;
        System.out.println(firstOccur(arr, target, 0));

    }
}