public class LastOccurance {
    public static int lastOccur(int arr[],int target,int i){
        if(i==arr.length){
            return -1;
        }
        int isFound=lastOccur(arr, target, i+1);
        if(arr[i]==target && isFound==-1){
         return i;
        }
        return isFound;
 
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6};
        int target=5;
        System.out.println(lastOccur(arr, target, 0));

    }
}
