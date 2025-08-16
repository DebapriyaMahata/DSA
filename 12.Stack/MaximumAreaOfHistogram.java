
import java.util.*;    
public class MaximumAreaOfHistogram {
    public static void maxArea(int height[]){
        int n=height.length;
        int nsr[]=new int[n];
        int nsl[]=new int[n];
        int maxArea=0;
        Stack<Integer> s=new Stack<>();
        //next smaller in  right
        for(int i=height.length-1;i>=0;i--){
           while(!s.isEmpty() && height[s.peek()]>=height[i]){
               s.pop();
           }
           if(s.isEmpty()){
              nsr[i]=n;
           }else{
              nsr[i]=s.peek();
           }
           s.push(i);
        }
        s.clear(); 
        for(int i=0;i<height.length;i++){
           while(!s.isEmpty() && height[s.peek()]>=height[i]){
               s.pop();
           }
           if(s.isEmpty()){
              nsl[i]=-1;
           }else{
              nsl[i]=s.peek();
           }
           s.push(i);
        }
        for(int i=0;i<height.length;i++){
           int hg=height[i];
           int width=nsr[i]-nsl[i]-1;
           int area=hg*width;
          
           maxArea=Math.max(maxArea, area);
        }
        System.out.println("maximum area of an histogram:"+maxArea);
    }
public static void main(String[] args) {
     int height[]={2,1,5,6,2,3};
     maxArea(height);

}
}
