public class SearchInASortedMatrix {
    public static boolean search(int matrix[][],int key){
        int row=0,col=matrix[0].length-1;
        while(row<matrix.length && col>=0){
            if(matrix[row][col]==key){
                System.out.println("key found at: ("+ row +","+col+")");
                return true;
            }else if(matrix[row][col]<key){
                row++;
            }else{
                col--;
            }
        }
        System.out.println("not found");
        return false;
    }
    public static void main(String[] args) {
        int matrix[][]={{1,2,3},{4,5,6},{7,8,9}};
        System.out.println(search(matrix, 9));
    }
}
