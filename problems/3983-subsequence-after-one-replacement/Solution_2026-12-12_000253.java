/*
 * Problem: 3983. Subsequence After One Replacement
 * Link: https://leetcode.com/problems/subsequence-after-one-replacement/
 * Language: java
 * Status: Accepted
 * Runtime: 12 ms (beats 94.12%)
 * Memory: 47.7 MB (beats 17.65%)
 * Date: 2026-12-11 18:32:53
 */

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        if (m == 0) return true;
        if (m > t.length()) return false;

        int i = 0; // max prefix of s matched with <= 1 replacement
        int j = 0; // max prefix of s matched with 0 replacements

        for (int k = 0; k < t.length(); k++) {
            char ch = t.charAt(k);
            if (s.charAt(i) == ch) i++;
            i = Math.max(i, j + 1);
            if (s.charAt(j) == ch) j++;
            if (i == m || j == m) return true;
        }
        return false;
    }
}