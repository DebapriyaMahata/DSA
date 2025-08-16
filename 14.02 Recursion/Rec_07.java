//array is sorted or not
public class Rec_07 {
    public static boolean cheack(int arr[],int i){
        if(i==arr.length-1){
            return true;
        }
        if(arr[i]>arr[i+1]){
            return false;
        }
        return cheack(arr, i+1);

    }
 public static void main(String[] args) {
    int arr[]={-11,2,3,4};
    System.out.println(cheack(arr, 0));
 }
    
}
