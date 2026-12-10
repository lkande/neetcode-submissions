class Solution {
    public boolean validTree(int n, int[][] edges) {
        if (edges == null || edges.length == 0) {
            return true;
        }
        Map<Integer, List<Integer>> adjMap = new HashMap<>();
        for(int[] edge : edges) {
            adjMap.computeIfAbsent(edge[0], k -> new ArrayList<>()).add(edge[1]);
            adjMap.computeIfAbsent(edge[1], k -> new ArrayList<>()).add(edge[0]);
        }

        Map<Integer, Boolean> visitedMap = new HashMap<>();
        visitedMap.put(edges[0][0], true);
        if (hasCycle(edges[0][0], adjMap, visitedMap, -1)) {
            return false;
        }
        // this loop can be replaced with visitedMap.size() == n;
        /*for (int key : adjMap.keySet()) {
            if (!visitedMap.getOrDefault(key, false)) {
                return false;
            }
        }
        return true; */
        return visitedMap.size() == n;
    }

    boolean hasCycle(int node, Map<Integer, List<Integer>> adjMap, Map<Integer, Boolean> visitedMap, int parent) {
        visitedMap.put(node, true);
        List<Integer> neighbors = adjMap.get(node);
        for (int n : neighbors) {
            if (n == parent) {
                continue;
            }
            if (visitedMap.containsKey(n)) {
                return true;
            }
            if (hasCycle(n, adjMap, visitedMap, node)) {
                return true;
            }
        }
        return false;
    }
}
