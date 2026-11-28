/*
 * Problem: 3947. Maximum Number of Items From Sale II
 * Link: https://leetcode.com/problems/maximum-number-of-items-from-sale-ii/
 * Language: java
 * Status: Accepted
 * Runtime: 49 ms (beats 53.06%)
 * Memory: 277.3 MB (beats 6.12%)
 * Date: 2026-11-28 18:28:25
 */

import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] freq = new int[n + 1];
        long globalMinPrice = Long.MAX_VALUE;
        
        for (int[] item : items) {
            freq[item[0]]++;
            globalMinPrice = Math.min(globalMinPrice, item[1]);
        }
        
        // Precompute number of valid bonus targets M_f for each factor f
        long[] maxBonusForFactor = new long[n + 1];
        for (int f = 1; f <= n; f++) {
            if (freq[f] == 0) continue;
            long multiplesCount = 0;
            for (int mult = f; mult <= n; mult += f) {
                multiplesCount += freq[mult];
            }
            maxBonusForFactor[f] = multiplesCount - 1;
        }
        
        // Each item i independently offers up to maxBonusForFactor[factor_i] 2-for-1 deals
        List<long[]> deals = new ArrayList<>();
        for (int[] item : items) {
            int f = item[0];
            long p = item[1];
            long bonus = maxBonusForFactor[f];
            if (bonus > 0 && p < 2 * globalMinPrice) {
                deals.add(new long[]{p, bonus});
            }
        }
        
        // Sort 2-for-1 deals by unit price ascending
        deals.sort((a, b) -> Long.compare(a[0], b[0]));
        
        long remaining = budget;
        long totalItems = 0;
        long best = remaining / globalMinPrice;
        
        for (long[] deal : deals) {
            long price = deal[0];
            long maxCopies = deal[1];
            
            if (remaining < price) break;
            
            long canBuy = Math.min(maxCopies, remaining / price);
            remaining -= canBuy * price;
            totalItems += canBuy * 2;
            
            best = Math.max(best, totalItems + remaining / globalMinPrice);
        }
        
        return (int) best;
    }
}