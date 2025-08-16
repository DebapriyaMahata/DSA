public class Substrrings {
    public static String getSubString(String str,int si,int ei){
        String newStr="";
        for(int i=si;i<ei;i++){
            newStr+=str.charAt(i);
        }
        return newStr;
    }
    public static void main(String[] args) {
        String str="hello world";
        System.out.println(str.substring(0,5));
        //System.out.println(getSubString(str, 0, 4));
    }
}
