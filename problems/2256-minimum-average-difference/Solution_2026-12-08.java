/*
 * Problem: 2256. Minimum Average Difference
 * Link: https://leetcode.com/problems/minimum-average-difference/
 * Language: java
 * Status: Accepted
 * Runtime: 5 ms (beats 92.02%)
 * Memory: 92.5 MB (beats 35.21%)
 * Date: 2026-12-08 07:36:20
 */

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        
        for (int num : nums) {
            totalSum += num;
        }
        
        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int ansIndex = 0;
        
        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;
            
            long leftAvg = leftSum / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : rightSum / (n - i - 1);
            
            long diff = Math.abs(leftAvg - rightAvg);
            
            if (diff < minDiff) {
                minDiff = diff;
                ansIndex = i;
            }
        }
        
        return ansIndex;
    }
}