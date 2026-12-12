/*
 * Problem: 3732. Maximum Product of Three Elements After One Replacement
 * Link: https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/
 * Language: java
 * Status: Accepted
 * Runtime: 5 ms (beats 94.55%)
 * Memory: 96.7 MB (beats 55.45%)
 * Date: 2026-12-12 06:13:15
 */

class Solution {
    public long maxProduct(int[] nums) {
        long max1 = 0;
        long max2 = 0;

        for (int num : nums) {
            long absVal = Math.abs((long) num);
            if (absVal > max1) {
                max2 = max1;
                max1 = absVal;
            } else if (absVal > max2) {
                max2 = absVal;
            }
        }

        return max1 * max2 * 100000L;
    }
}