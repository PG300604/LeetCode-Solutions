/*
 * Problem: 3561. Resulting String After Adjacent Removals
 * Link: https://leetcode.com/problems/resulting-string-after-adjacent-removals/
 * Language: java
 * Status: Accepted
 * Runtime: 82 ms (beats 81.65%)
 * Memory: 47.7 MB (beats 66.97%)
 * Date: 2026-12-05 06:01:26
 */

class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();
        
        for (char c : s.toCharArray()) {
            int len = stack.length();
            if (len > 0) {
                char top = stack.charAt(len - 1);
                int diff = Math.abs(top - c);
                if (diff == 1 || diff == 25) {
                    stack.deleteCharAt(len - 1);
                    continue;
                }
            }
            stack.append(c);
        }
        
        return stack.toString();
    }
}