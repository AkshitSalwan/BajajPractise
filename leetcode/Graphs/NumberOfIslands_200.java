class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
          int m = grid[0].length;
        int islands = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == '1') {
                      islands++;
                    dfs(grid, n, m, i, j);
                }
            }
        }
        return islands;
    }

    void dfs(char[][] grid, int n, int m, int i, int j) {
        if (i < 0 || i >= n || j < 0 || j >= m) {
              return;
        }
        if (grid[i][j] == '0' || grid[i][j] == 'V') {
            return;
        }
        grid[i][j] = 'V';
        dfs(grid, n, m, i + 1, j);
        dfs(grid, n, m, i, j + 1);
        dfs(grid, n, m, i - 1, j);
        dfs(grid, n, m, i, j - 1);
    }
}
