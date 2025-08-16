import java.util.*;
public class DetectCycle2 {
    static class Edge{
        int src;
        int dest;
        public Edge(int s,int d){
            this.src=s;
            this.dest=d;
        }
    }
   public static boolean detectCycle(ArrayList<Edge>[] graph){
     boolean vis[]=new boolean[graph.length];
     boolean stack[]=new boolean[graph.length];

    for(int i=0;i<graph.length;i++){
       if(!vis[i]){
          if(detectCycleUtil(graph,i,vis,stack)){
            return true;
          }
       }
    }
    return false;
   }
    public static boolean detectCycleUtil(ArrayList<Edge>[] graph,int curr,boolean vis[],boolean[] stack){
        vis[curr]=true;
        stack[curr]=true;

        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            if(stack[e.dest]){
                return  true;
            }
            if(!vis[e.dest] && detectCycleUtil(graph, e.dest, vis, stack)){
                   return true;
            }
        }
        stack[curr]=false;
        return false;
    }
     public static void createGraph( ArrayList<Edge>[] graph){
       for(int i=0;i<graph.length;i++){
          graph[i]=new ArrayList<>();
       }

        //0th vertex
        graph[0].add(new Edge(0, 1));
       //1st vertex
        
        graph[1].add(new Edge(1, 3));
        //2nd vertex
        graph[2].add(new Edge(2, 1));
        
        //3rd vertex
        
        graph[3].add(new Edge(3, 2));
        
    }
   public static void main(String[] args) {
         int v=4;
        ArrayList<Edge>[] graph=new ArrayList[v];
        createGraph(graph);
        System.out.println(detectCycle(graph));
   } 
}
