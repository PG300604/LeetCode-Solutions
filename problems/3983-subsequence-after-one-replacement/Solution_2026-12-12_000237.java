/*
 * Problem: 3983. Subsequence After One Replacement
 * Link: https://leetcode.com/problems/subsequence-after-one-replacement/
 * Language: java
 * Status: Accepted
 * Runtime: 12 ms (beats 94.12%)
 * Memory: 47.4 MB (beats 73.53%)
 * Date: 2026-12-11 18:32:37
 */

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        if(s.length() > t.length()) return false;
        int i=0, j=0, m=s.length();
        for(int k=0;k<t.length();k++){
            char ch=t.charAt(k);
            if(s.charAt(i)==(ch)) i++;
            i=Math.max(i, j+1);
            if(s.charAt(j)==(ch)) j++;
            if(i==m || j==m) return true;
        }
        return false;
    }
}