import java.util.ArrayList;

public class HasPath {
    static class Edge{
        int src;
        int dest;
        public Edge(int s,int d){
            this.src=s;
            this.dest=d;
        }
    }
    public static void createGraph( ArrayList<Edge>[] graph){
       for(int i=0;i<graph.length;i++){
          graph[i]=new ArrayList<>();
       }

        //0th vertex
        graph[0].add(new Edge(0, 1));
       //1st vertex
        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 2));
        graph[1].add(new Edge(1, 3));
        //2nd vertex
        graph[2].add(new Edge(2, 1));
        graph[2].add(new Edge(2, 3));
        graph[2].add(new Edge(2, 4));
        //3rd vertex
        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 2));
        //4th vertex
        graph[4].add(new Edge(4, 2));
    }
    public static boolean HasPath(ArrayList<Edge>[] graph,int src,int dest,boolean vis[]){
          if(src==dest){
            return true;
          }
          vis[src]=true;
     for(int i=0;i<graph[src].size();i++){
        Edge e=graph[src].get(i);
        if(!vis[e.dest] && HasPath(graph,e.dest,dest,vis)){
            return true;
        }
     }
     return false;
    }
    public static void main(String[] args) {
        int v=5;
        ArrayList<Edge>[] graph=new ArrayList[v];
        createGraph(graph);
        HasPath(graph,0,4,new boolean[v]);
    }
}
