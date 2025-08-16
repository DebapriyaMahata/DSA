public class BST_02 {
    static class Node{
        Node left;
        Node right;
        int data;
        Node (int data){
            this.data=data;
        }
    }
    public static Node insert(Node root,int val){
        if(root==null){
            root=new Node(val);
            return root;
        }
        if(root.data>val){
          root.left=insert(root.left, val);
        }else{
           root.right=insert(root.right, val);
        }
        return root;
    }
    public static void inOrder(Node root){
        if(root==null){
            return;
        }
        inOrder(root.left);
        System.out.print(root.data+" ");
        inOrder(root.right);
    }

    //search in a BST
    public  static boolean search(Node root,int val){
        if(root==null)return false;

        if(root.data==val){
            return true;
        }
        if(root.data>val){
            return search(root.left, val);

        }else{
            return search(root.right, val);
        }
    }
public static void main(String[] args) {

  int values[]={6,2,1,4,3,5,9,7,8,10};
  Node root=null;
  for(int i=0;i<values.length;i++){
     root=insert(root, values[i]);
  }
  inOrder(root);
  System.out.println();
  System.out.println(search(root,1));

}
}
