/*
 * Problem: 1844. Replace All Digits with Characters
 * Link: https://leetcode.com/problems/replace-all-digits-with-characters/
 * Language: java
 * Status: Accepted
 * Runtime: 0 ms (beats 100.00%)
 * Memory: 42.2 MB (beats 87.60%)
 * Date: 2026-12-13 20:02:47
 */

class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();
        
        for (int i = 1; i < chars.length; i += 2) {
            // Convert char digit (e.g., '3') to int (3) and add to previous char
            int shift = chars[i] - '0';
            chars[i] = (char) (chars[i - 1] + shift);
        }
        
        return new String(chars);
    }
}