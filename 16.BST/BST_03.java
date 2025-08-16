//*DELETE NODE FROM BST *//
public class BST_03 {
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



    public static Node delete(Node root,int val){
        
        if(root.data>val){
            root.left= delete(root.left, val);
        }else if(root.data<val){
           root.right=delete(root.right, val);

        }else{
            // case 1: for leaf node
            if(root.left==null && root.right==null){
                return null;
            }
            // case 2: for single child

            if(root.left==null){
                return root.right;
            }
            if(root.right==null)return root.left;

            //case 3: for 2 children
            Node Is=inorderSuCCESOR(root.right);
            root.data=Is.data;
            root.right=delete(root.right, val);
        }
        return root;
    }
    public static Node inorderSuCCESOR(Node root){
        while(root.left!=null){
            root=root.left;
        }
        return root;
    }
public static void main(String[] args) {

  int values[]={6,2,1,4,3,5,9,7,8,10};
  Node root=null;
  for(int i=0;i<values.length;i++){
     root=insert(root, values[i]);
  }
  delete(root, 7);
  inOrder(root);
}

}
