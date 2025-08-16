public class DiaMeterOfAtreeN {
    static class Node{
        int data;
        Node left;
        Node right;
        public Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }

    }
    static class Info{
        int height;
        int diameter;
        public Info(int height,int diameter){
            this.height=height;
            this.diameter=diameter;
        }
        public static Info diameterN(Node root){
            if(root==null){
                return new Info(0, 0);
            }
           Info leftInfo=diameterN(root.left);
           Info rightInfo=diameterN(root.right);
           int dia=Math.max(Math.max(leftInfo.diameter,rightInfo.diameter),leftInfo.height+rightInfo.height+1);
           int ht=Math.max(leftInfo.height,rightInfo.height)+1;
           return new Info(ht, dia);
        }
    }
    public static void main(String[] args) {
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right.right=new Node(6);
        root.left.left.left=new Node(4);

        Info result = Info.diameterN(root);
        System.out.println("Height: " + result.height);
        System.out.println("Diameter: " + result.diameter);
    }
}
