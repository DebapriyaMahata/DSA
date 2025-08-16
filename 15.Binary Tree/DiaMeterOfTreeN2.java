public class DiaMeterOfTreeN2 {
    static class Node{
        int data;
        Node left;
        Node right;
        public Node(int data){
            this.data=data;
            this.left=left;
            this.right=right;
        }

    }
    public static int height(Node root){
        if(root==null){
            return 0;
        }
        int lh=height(root.left);
        int rh=height(root.right);
        return Math.max(lh,rh)+1;
    }
    public static int diameter(Node root){
        if(root==null){
            return 0;
        }
        int lh=height(root.left);
        int lDiameter=diameter(root.left);
        int rh=height(root.right);
        int rDiameter=diameter(root.right);

        int selfDia=lh+rh+1;

        return Math.max(selfDia,Math.max(lDiameter,rDiameter));

        
    }
    public static void main(String[] args) {
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right.right=new Node(6);
       
       System.out.println(diameter(root));
        

    }
}
