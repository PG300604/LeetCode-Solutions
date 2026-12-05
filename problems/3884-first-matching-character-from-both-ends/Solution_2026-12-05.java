/*
 * Problem: 3884. First Matching Character From Both Ends
 * Link: https://leetcode.com/problems/first-matching-character-from-both-ends/
 * Language: java
 * Status: Accepted
 * Runtime: 1 ms (beats 82.46%)
 * Memory: 42.8 MB (beats 76.32%)
 * Date: 2026-12-05 06:05:08
 */

class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        
        for (int i = 0; i <= n / 2; i++) {
            if (s.charAt(i) == s.charAt(n - 1 - i)) {
                return i;
            }
        }
        
        return -1;
    }
}