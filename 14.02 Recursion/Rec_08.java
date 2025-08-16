//Searching
public class Rec_08 {
    public static int linear(int arr[],int i,int target){
        if(i==arr.length)return -1;
        if(arr[i]==target){
            return i;
        }
        else return linear(arr, i+1, target); 
    }

    //Binary Search
    public static int binarySearch(int arr[],int s,int e,int target){
        if(e<s)return -1;
        int mid=s+(e-s)/2;
        if(arr[mid]==target)return mid;

        if(arr[mid]<target){
            return binarySearch(arr, mid+1, e, target);
        }else{
            return binarySearch(arr, s, mid-1, target);
        }

    }

    //Rotated binary search
    
    public static void main(String[] args) {
        int arr[]={2,3,6,8,111,2222};
        System.out.println(binarySearch(arr, 0, 5, 8));
        //System.out.println(linear(arr, 0, 60));
    }
}
