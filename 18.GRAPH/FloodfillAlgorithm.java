public class FloodfillAlgorithm {
     public static void helper(int[][] image, int sr, int sc, int originalColor, int newColor, boolean[][] vis) {
        int n = image.length;
        int m = image[0].length;
        
        if (sr < 0 || sr >= n || sc < 0 || sc >= m || vis[sr][sc] || image[sr][sc] != originalColor) {
            return;
        }

        image[sr][sc] = newColor;
        vis[sr][sc] = true;

        helper(image, sr - 1, sc, originalColor, newColor, vis); // up
        helper(image, sr + 1, sc, originalColor, newColor, vis); // down
        helper(image, sr, sc - 1, originalColor, newColor, vis); // left
        helper(image, sr, sc + 1, originalColor, newColor, vis); // right
    }

    public static int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int originalColor = image[sr][sc];
        if (originalColor == color) return image; // Avoid infinite loop

        boolean[][] vis = new boolean[image.length][image[0].length];
        helper(image, sr, sc, originalColor, color, vis);
        return image;
    }
    public static void main(String[] args) {
        int image[][]={{1,1,1},{1,1,0},{1,0,1}};
        int sr=1,sc=1,color=2;
        floodFill(image,sr,sc,color);
        for(int i=0;i<image.length;i++){
            for(int j=0;j<image[0].length;j++){
                  System.out.print(image[i][j]+" ");
            }
            System.out.println();
        }

    }
}
