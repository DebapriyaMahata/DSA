//print n to 1
public class Rec_01 {
     public static void print(int n){
        if(n==1){
            System.out.print(1);
            return;
        }
        System.out.print(n+" ");
        print(n-1);
     }
    public static void main(String[] args) {
        int n=5;
        print(n);
    }
}