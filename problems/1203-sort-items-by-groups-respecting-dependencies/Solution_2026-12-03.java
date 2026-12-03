/*
 * Problem: 1203. Sort Items by Groups Respecting Dependencies
 * Link: https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/
 * Language: java
 * Status: Accepted
 * Runtime: 33 ms (beats 54.19%)
 * Memory: 73.2 MB (beats 38.06%)
 * Date: 2026-12-03 09:29:48
 */

import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Assign unique group IDs to items with group[i] == -1
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupId++;
            }
        }

        // 2. Initialize graphs and indegree arrays for both items and groups
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupIndegree = new int[groupId];
        for (int i = 0; i < groupId; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // 3. Populate edges from beforeItems
        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                // Add a group dependency only if items belong to different groups
                if (group[prev] != group[curr]) {
                    groupGraph.get(group[prev]).add(group[curr]);
                    groupIndegree[group[curr]]++;
                }
            }
        }

        // 4. Topologically sort groups and items independently
        List<Integer> groupOrder = topologicalSort(groupGraph, groupIndegree);
        List<Integer> itemOrder = topologicalSort(itemGraph, itemIndegree);

        // If either has a cycle, no valid ordering exists
        if (groupOrder.isEmpty() || itemOrder.isEmpty()) {
            return new int[0];
        }

        // 5. Group the sorted items by their assigned group
        Map<Integer, List<Integer>> orderedGroups = new HashMap<>();
        for (int item : itemOrder) {
            orderedGroups.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        // 6. Flatten the buckets following the valid groupOrder
        int[] result = new int[n];
        int idx = 0;
        for (int grp : groupOrder) {
            List<Integer> itemsInGroup = orderedGroups.get(grp);
            if (itemsInGroup != null) {
                for (int item : itemsInGroup) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    private List<Integer> topologicalSort(List<List<Integer>> graph, int[] indegree) {
        int size = indegree.length;
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int next : graph.get(curr)) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order.size() == size ? order : new ArrayList<>();
    }
}