public class UpdateIthBit {
    public static int setIthBit(int n,int i){
         int bitMask=1<<i;
         return bitMask | n;
    }
    public static int clearIthBit(int n,int i){
        int bitMask=~(1<<i);
        return bitMask & n;
    }
    public static int UpdateIthBit(int n,int i,int newbit){
        // if(newbit==0){
        //    return clearIthBit(n, i);
        // }else{
        //    return setIthBit(n, i);
        // }

        n=clearIthBit(n, i);
        int bitMask=newbit<<i;
        return bitMask |n;
    }
    public static void main(String[] args) {
       System.out.println(UpdateIthBit(10,2,1));
    }
}
