/*
 * Problem: 2086. Minimum Number of Food Buckets to Feed the Hamsters
 * Link: https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/
 * Language: java
 * Status: Accepted
 * Runtime: 4 ms (beats 100.00%)
 * Memory: 45.8 MB (beats 96.52%)
 * Date: 2026-12-07 18:36:07
 */

class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // Prioritize placing a bucket to the right (i + 1)
                // so it can potentially feed a hamster at (i + 2)
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    i += 2; // Skip i+1 (bucket) and i+2 (already fed if it's 'H')
                } 
                // Fallback: place a bucket to the left (i - 1)
                else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                } 
                // Trapped hamster with no adjacent empty space
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}