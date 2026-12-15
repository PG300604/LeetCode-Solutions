/*
 * Problem: 2088. Count Fertile Pyramids in a Land
 * Link: https://leetcode.com/problems/count-fertile-pyramids-in-a-land/
 * Language: java
 * Status: Accepted
 * Runtime: 11 ms (beats 89.47%)
 * Memory: 69.1 MB (beats 10.53%)
 * Date: 2026-12-15 18:09:13
 */

class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        // Reverse the grid rows to reuse the same helper for inverse pyramids
        int[][] reversedGrid = new int[m][n];
        for (int i = 0; i < m; i++) {
            reversedGrid[i] = grid[m - 1 - i].clone();
        }
        
        return countRegularPyramids(grid, m, n) + countRegularPyramids(reversedGrid, m, n);
    }
    
    private int countRegularPyramids(int[][] grid, int m, int n) {
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            dp[i] = grid[i].clone();
        }
        
        int totalPyramids = 0;
        
        // Iterate bottom-up; edge columns (0 and n-1) can never be an apex of height >= 2
        for (int r = m - 2; r >= 0; r--) {
            for (int c = 1; c < n - 1; c++) {
                if (dp[r][c] == 1) {
                    int minBelow = Math.min(dp[r + 1][c - 1], 
                                   Math.min(dp[r + 1][c], dp[r + 1][c + 1]));
                    dp[r][c] = 1 + minBelow;
                    totalPyramids += dp[r][c] - 1;
                }
            }
        }
        
        return totalPyramids;
    }
}