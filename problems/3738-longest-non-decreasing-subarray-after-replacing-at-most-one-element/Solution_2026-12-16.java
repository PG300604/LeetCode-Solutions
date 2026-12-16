/*
 * Problem: 3738. Longest Non-Decreasing Subarray After Replacing at Most One Element
 * Link: https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/
 * Language: java
 * Status: Accepted
 * Runtime: 17 ms (beats 56.71%)
 * Memory: 116.9 MB (beats 53.66%)
 * Date: 2026-12-16 17:42:59
 */

class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] left = new int[n];
        int[] right = new int[n];

        // 1. Longest non-decreasing subarray ending at index i
        left[0] = 1;
        int maxLen = 1;
        for (int i = 1; i < n; i++) {
            left[i] = (nums[i] >= nums[i - 1]) ? left[i - 1] + 1 : 1;
            maxLen = Math.max(maxLen, left[i]);
        }

        // 2. Longest non-decreasing subarray starting at index i
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = (nums[i] <= nums[i + 1]) ? right[i + 1] + 1 : 1;
        }

        // 3. Evaluate replacing nums[i] for every index i
        for (int i = 0; i < n; i++) {
            // Extend from the left by replacing nums[i]
            if (i > 0) {
                maxLen = Math.max(maxLen, left[i - 1] + 1);
            }
            // Extend from the right by replacing nums[i]
            if (i < n - 1) {
                maxLen = Math.max(maxLen, right[i + 1] + 1);
            }
            // Bridge left and right subarrays if nums[i - 1] <= nums[i + 1]
            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                maxLen = Math.max(maxLen, left[i - 1] + 1 + right[i + 1]);
            }
        }

        return maxLen;
    }
}