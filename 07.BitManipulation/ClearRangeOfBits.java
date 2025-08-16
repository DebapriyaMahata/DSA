public class ClearRangeOfBits {
    public static int clearIBits(int n ,int i){
        int bitMask=(~0)<<i;
        return n & bitMask;
    }
    public static int clearRangeOfBits(int n,int i,int j){
        int a=clearIBits(n, j+1);
        int b=(1<<i)-1;
        return (a|b)&n;
    }
    public static void main(String[] args) {
        System.out.println(clearRangeOfBits(51,1,4));
    }
}
