/*
 * Problem: 2301. Match Substring After Replacement
 * Link: https://leetcode.com/problems/match-substring-after-replacement/
 * Language: java
 * Status: Accepted
 * Runtime: 99 ms (beats 92.86%)
 * Memory: 46.2 MB (beats 92.86%)
 * Date: 2026-12-09 06:08:25
 */

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean[128][128];
        
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }
        
        int n = s.length();
        int m = sub.length();
        
        for (int i = 0; i <= n - m; i++) {
            boolean isMatch = true;
            for (int j = 0; j < m; j++) {
                char subChar = sub.charAt(j);
                char sChar = s.charAt(i + j);
                
                if (subChar != sChar && !canReplace[subChar][sChar]) {
                    isMatch = false;
                    break;
                }
            }
            if (isMatch) {
                return true;
            }
        }
        
        return false;
    }
}