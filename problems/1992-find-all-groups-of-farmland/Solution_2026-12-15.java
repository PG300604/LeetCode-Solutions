/*
 * Problem: 1992. Find All Groups of Farmland
 * Link: https://leetcode.com/problems/find-all-groups-of-farmland/
 * Language: java
 * Status: Accepted
 * Runtime: 3 ms (beats 100.00%)
 * Memory: 90.2 MB (beats 93.50%)
 * Date: 2026-12-15 18:10:21
 */

import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                // Skip forested cells
                if (land[r][c] == 0) {
                    continue;
                }

                // Skip if this cell is part of an already-discovered rectangle
                boolean hasTopNeighbor = (r > 0 && land[r - 1][c] == 1);
                boolean hasLeftNeighbor = (c > 0 && land[r][c - 1] == 1);
                if (hasTopNeighbor || hasLeftNeighbor) {
                    continue;
                }

                // (r, c) is the top-left corner; expand down and right to find bottom-right
                int r2 = r;
                while (r2 + 1 < m && land[r2 + 1][c] == 1) {
                    r2++;
                }

                int c2 = c;
                while (c2 + 1 < n && land[r][c2 + 1] == 1) {
                    c2++;
                }

                result.add(new int[]{r, c, r2, c2});
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}