public class Transposse {
    public static void print(int matrix[][]){
       int n=matrix.length;
       int m=matrix[0].length;
       for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            System.out.print(matrix[i][j]+" ");
        }
        System.out.println();
      }
    }
    public static void main(String[] args) {
       int matrix[][]= {{1,2,3},{4,5,6}};
       int row=2;
       int col=3;
       int transposee[][]=new int[3][2];
       for(int i=0;i<row;i++){
         for(int j=0;j<col;j++){
             transposee[j][i]=matrix[i][j];
         }
       }
       print(transposee);
    }
}
