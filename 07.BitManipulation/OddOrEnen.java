public class OddOrEnen {
    public static void isOddOrEven(int n){
        int bitmask=1;
        if((n & 1)==0){
         System.out.println("even number");
        }else{
            System.out.println("odd number");
        }
    }
    public static void main(String[] args) {
        isOddOrEven(0);
        isOddOrEven(7);
        isOddOrEven(10);
    }
}
