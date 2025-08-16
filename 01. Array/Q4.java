public class Q4 {
    public static int  trappedRainWater(int height[]){
        int n=height.length;
        int res=0,l=0,r=n-1;
        int rMax=height[r],lmax=height[l];
        while(l<r){
            if(lmax<rMax){
                l++;
                lmax=Math.max(height[l], lmax);
                res+=lmax-height[l];
            }else{
                r--;
                rMax=Math.max(height[r],rMax);
                res+=rMax-height[r];
            }
        }
         return res;
    }
    public static void main(String[] args) {
        int height[]={0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(trappedRainWater(height));
    }
}
