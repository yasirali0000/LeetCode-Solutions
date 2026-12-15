class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int oldColor = image[sr][sc];
        if (oldColor == color) {
            return image;
        }
        dfs(image, sr, sc, oldColor, color);
        return image;
    }
    public void dfs(int[][] image, int r, int c, int oldColor, int color) {
        int m = image.length;
        int n = image[0].length;
        // Boundary check
        if (r < 0 || c < 0 || r >= m || c >= n) {
            return;
        }
        // Check original color
        if (image[r][c] != oldColor) {
            return;
        }
        // Change color
        image[r][c] = color;
        // 4 directions
        dfs(image, r - 1, c, oldColor, color); // Up
        dfs(image, r + 1, c, oldColor, color); // Down
        dfs(image, r, c - 1, oldColor, color); // Left
        dfs(image, r, c + 1, oldColor, color); // Right
    }
}
