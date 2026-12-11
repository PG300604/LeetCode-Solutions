/*
 * Problem: 3983. Subsequence After One Replacement
 * Link: https://leetcode.com/problems/subsequence-after-one-replacement/
 * Language: java
 * Status: Accepted
 * Runtime: 17 ms (beats 61.76%)
 * Memory: 47.7 MB (beats 25.00%)
 * Date: 2026-12-11 18:32:18
 */

import java.util.Arrays;

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        // Edge cases
        if (n == 0) return true;
        if (n > m) return false;
        
        // pref[k] = earliest index in t where s[0...k-1] finishes matching
        int[] pref = new int[n + 1];
        Arrays.fill(pref, m);
        pref[0] = -1;
        
        int i = 0;
        for (int j = 0; j < m && i < n; j++) {
            if (s.charAt(i) == t.charAt(j)) {
                pref[i + 1] = j;
                i++;
            }
        }
        
        // Already a subsequence with 0 replacements
        if (i == n) return true;
        
        // suff[k] = latest index in t where s[k...n-1] starts matching
        int[] suff = new int[n + 1];
        Arrays.fill(suff, -1);
        suff[n] = m;
        
        i = n - 1;
        for (int j = m - 1; j >= 0 && i >= 0; j--) {
            if (s.charAt(i) == t.charAt(j)) {
                suff[i] = j;
                i--;
            }
        }
        
        // Check if replacing s[k] allows matching a character in t strictly between pref[k] and suff[k + 1]
        for (int k = 0; k < n; k++) {
            if (pref[k] < m && suff[k + 1] > -1 && pref[k] + 1 < suff[k + 1]) {
                return true;
            }
        }
        
        return false;
    }
}