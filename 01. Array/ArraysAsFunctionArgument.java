public class ArraysAsFunctionArgument {
    public static void update(int arr[],int nonChangeble){
        nonChangeble=10;
        for(int i=0;i<arr.length;i++){
            arr[i]=arr[i]+1;
        }
    }
    public static void main(String[] args) {
        int arr[]={97,98,99};
        int nonChangeble=5;
        update(arr,nonChangeble);
        System.out.println(nonChangeble);
        for(int i=0;i<arr.length;i++){
           System.out.print(arr[i]+ " ");
        }

    }
}
