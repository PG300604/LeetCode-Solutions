/*
 * Problem: 2097. Valid Arrangement of Pairs
 * Link: https://leetcode.com/problems/valid-arrangement-of-pairs/
 * Language: java
 * Status: Accepted
 * Runtime: 170 ms (beats 66.67%)
 * Memory: 286.6 MB (beats 14.00%)
 * Date: 2026-12-07 18:36:57
 */

import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> outMinusIn = new HashMap<>();

        // 1. Build adjacency list and compute (outDegree - inDegree)
        for (int[] pair : pairs) {
            int u = pair[0], v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);
            outMinusIn.put(u, outMinusIn.getOrDefault(u, 0) + 1);
            outMinusIn.put(v, outMinusIn.getOrDefault(v, 0) - 1);
        }

        // 2. Identify the starting node
        int startNode = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : outMinusIn.entrySet()) {
            if (entry.getValue() == 1) {
                startNode = entry.getKey();
                break;
            }
        }

        // 3. Iterative Hierholzer's algorithm to find the Eulerian path
        List<Integer> path = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int u = stack.peek();
            Deque<Integer> neighbors = adj.get(u);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.poll());
            } else {
                path.add(stack.pop());
            }
        }

        // 4. Reverse the vertex list and form the output pairs
        Collections.reverse(path);
        int[][] result = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }
}