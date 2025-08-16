public class PowerOfTowORNot {
    public static void isPoWer(int n){
        if((n &(n-1))==0){
            System.out.println("yes");
        }else{
            System.out.println("no");
        }
    }
    public static void main(String[] args) {
        isPoWer(16);
    }
}
