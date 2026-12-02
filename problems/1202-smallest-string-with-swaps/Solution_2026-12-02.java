/*
 * Problem: 1202. Smallest String With Swaps
 * Link: https://leetcode.com/problems/smallest-string-with-swaps/
 * Language: java
 * Status: Accepted
 * Runtime: 48 ms (beats 45.85%)
 * Memory: 85.2 MB (beats 78.06%)
 * Date: 2026-12-02 18:11:25
 */

import java.util.*;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        UnionFind uf = new UnionFind(n);

        // 1. Group connected indices
        for (List<Integer> pair : pairs) {
            uf.union(pair.get(0), pair.get(1));
        }

        // 2. Collect characters belonging to each connected component
        // PriorityQueue keeps characters sorted lexicographically
        Map<Integer, PriorityQueue<Character>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = uf.find(i);
            groups.computeIfAbsent(root, k -> new PriorityQueue<>()).offer(s.charAt(i));
        }

        // 3. Reconstruct the smallest string
        StringBuilder result = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            int root = uf.find(i);
            result.append(groups.get(root).poll());
        }

        return result.toString();
    }

    private static class UnionFind {
        private final int[] parent;
        private final int[] rank;

        public UnionFind(int size) {
            parent = new int[size];
            rank = new int[size];
            for (int i = 0; i < size; i++) {
                parent[i] = i;
            }
        }

        public int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]); // Path compression
            }
            return parent[x];
        }

        public void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX != rootY) {
                // Union by rank
                if (rank[rootX] > rank[rootY]) {
                    parent[rootY] = rootX;
                } else if (rank[rootX] < rank[rootY]) {
                    parent[rootX] = rootY;
                } else {
                    parent[rootY] = rootX;
                    rank[rootX]++;
                }
            }
        }
    }
}