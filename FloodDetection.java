
public class FloodDetection {

    // Finds the size of the connected flooded region
    public static int floodedRegionSize(String[] grid, int startR, int startC) {

        if (grid == null || grid.length == 0 || grid[0].isEmpty()) {
            return 0;
        }

        int rows = grid.length;
        int cols = grid[0].length();

        if (startR < 0 || startR >= rows ||
            startC < 0 || startC >= cols) {
            return 0;
        }

        if (grid[startR].charAt(startC) != '.') {
            return 0;
        }

        boolean[][] visited = new boolean[rows][cols];

        return floodDfs(grid, startR, startC, visited);
    }

    // DFS helper method
    private static int floodDfs(String[] grid, int r, int c,
                                boolean[][] visited) {

        int rows = grid.length;
        int cols = grid[0].length();

        if (r < 0 || r >= rows || c < 0 || c >= cols) {
            return 0;
        }

        if (visited[r][c] || grid[r].charAt(c) != '.') {
            return 0;
        }

        visited[r][c] = true;

        int area = 1;

        area += floodDfs(grid, r - 1, c, visited);
        area += floodDfs(grid, r + 1, c, visited);
        area += floodDfs(grid, r, c - 1, visited);
        area += floodDfs(grid, r, c + 1, visited);

        return area;
    }

    // Calculates trapped rainwater between roof elevations
    public static long waterTrapped(int[] heights) {

        if (heights == null || heights.length < 3) {
            return 0L;
        }

        int left = 0;
        int right = heights.length - 1;

        int leftMax = heights[left];
        int rightMax = heights[right];

        long trapped = 0L;

        while (left < right) {

            if (leftMax <= rightMax) {
                left++;

                if (heights[left] > leftMax) {
                    leftMax = heights[left];
                } else {
                    trapped += (long) leftMax - heights[left];
                }

            } else {
                right--;

                if (heights[right] > rightMax) {
                    rightMax = heights[right];
                } else {
                    trapped += (long) rightMax - heights[right];
                }
            }
        }

        return trapped;
    }
}