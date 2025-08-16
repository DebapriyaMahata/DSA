import java.util.*;
import java.util.LinkedList;


public class ConnectedComponents {
     static class Edge{
        int src;
        int dest;
        int wt;
        public Edge(int src,int dest,int wt){
            this.src=src;
            this.dest=dest;
            this.wt=wt;
        }

    }
    public static void createGraph( ArrayList<Edge> graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i]=new ArrayList<>();
        }
        //0th vertex
        graph[0].add(new Edge(0, 1, 1));
       //1st vertex
        graph[1].add(new Edge(1, 0, 1));
        graph[1].add(new Edge(1, 2, 1));
        graph[1].add(new Edge(1, 3, 1));
        //2nd vertex
        graph[2].add(new Edge(2, 1, 1));
        graph[2].add(new Edge(2, 3, 1));
        graph[2].add(new Edge(2, 4, 1));
        //3rd vertex
        graph[3].add(new Edge(3, 1, 1));
        graph[3].add(new Edge(3, 2, 1));
        //4th vertex
        graph[4].add(new Edge(4, 2, 1));

        //2's neighbour
        /*for(int i=0;i<graph[2].size();i++){
            Edge e=graph[2].get(i);
            System.out.print(e.dest+" ");
        }*/
    }
    //BFS
    public static void bfs(ArrayList<Edge>[]graph){
      boolean vis[]=new boolean[graph.length];
      for(int i=0;i<graph.length;i++){
        if(!vis[i]){
            bfsutil(graph,vis);
        }
      }
    }
    public static void bfsutil(ArrayList<Edge>[]graph,boolean visited[]){
        Queue<Integer> q=new LinkedList<>();
        

        q.add(0);
        while(!q.isEmpty()){
            int curr=q.remove();
            if(visited[curr]==false){
                visited[curr]=true;
                System.out.print(curr+" ");

                for(int i=0;i<graph[curr].size();i++){
                    Edge e=graph[curr].get(i);
                    q.add(e.dest);
                }

            }
        }
    }
    
    //DFS
    public static void dfs(ArrayList<Edge>[]graph){
      boolean vis[]=new boolean[graph.length];
      for(int i=0;i<graph.length;i++){
            if(!vis[i])
            dfsUtil(graph, i, vis);
      }
    }
    public static void dfsUtil(ArrayList<Edge>[]graph,int curr,boolean vis[]){
        System.out.print(curr+" ");
        vis[curr]=true;

        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            if(vis[e.dest]==false){
                dfsUtil(graph, e.dest, vis);
            }
        }
    }
    public static void main(String[] args) {
        int v=5;
        ArrayList<Edge>[]graph=new ArrayList[v];
        createGraph(graph);
       //bfs(graph);
       dfs(graph);
    }
}
