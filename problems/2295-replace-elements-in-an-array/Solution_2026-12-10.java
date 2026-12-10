/*
 * Problem: 2295. Replace Elements in an Array
 * Link: https://leetcode.com/problems/replace-elements-in-an-array/
 * Language: java
 * Status: Accepted
 * Runtime: 31 ms (beats 95.15%)
 * Memory: 142.9 MB (beats 32.53%)
 * Date: 2026-12-10 17:16:29
 */

import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> indexMap = new HashMap<>(nums.length);
        
        for (int i = 0; i < nums.length; i++) {
            indexMap.put(nums[i], i);
        }
        
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            
            int idx = indexMap.remove(oldVal);
            nums[idx] = newVal;
            indexMap.put(newVal, idx);
        }
        
        return nums;
    }
}