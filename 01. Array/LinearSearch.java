public class LinearSearch {
    public static  int linearSearch(int arr[],int key){
         for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                return i;
            }
         }
         return -1;
    }
    public static void main(String[] args) {
        int arr[]={10,15,20,25};
        int key=20;
        int idx=linearSearch(arr, key);
        if(key==-1){
            System.out.println("key not found");
        }
        System.out.println("key found at "+ idx);
    }
}
