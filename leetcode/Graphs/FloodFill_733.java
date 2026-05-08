class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int target = image[sr][sc];
        int n = image.length, m = image[0].length;
        if (target == color) {
            return image;
        }
        dfs(image, sr, sc, color, n, m, target);
        return image;
    }

    public void dfs(int[][] image, int i, int j, int color, int n, int m, int target) {
        if (i < 0 || i >= n || j < 0 || j >= m || image[i][j] != target) {
            return;
        }
        image[i][j] = color;

        dfs(image, i + 1, j, color, n, m, target);
        dfs(image, i - 1, j, color, n, m, target);
        dfs(image, i, j + 1, color, n, m, target);
        dfs(image, i, j - 1, color, n, m, target);
    }
}
