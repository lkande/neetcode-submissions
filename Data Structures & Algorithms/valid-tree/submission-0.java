class Solution {
    public boolean validTree(int n, int[][] edges) {
        Map<Integer, List<Integer>> adjMap = new HashMap<>();
        for(int[] edge : edges) {
            adjMap.computeIfAbsent(edge[0], k -> new ArrayList<>()).add(edge[1]);
            adjMap.computeIfAbsent(edge[1], k -> new ArrayList<>()).add(edge[0]);
        }

        Map<Integer, Boolean> visitedMapOuter = new HashMap<>();
        for (Map.Entry<Integer, List<Integer>> entry : adjMap.entrySet()) {
            Map<Integer, Boolean> visitedMap = new HashMap<>();
            visitedMap.put(entry.getKey(), true);
            visitedMapOuter.put(entry.getKey(), true);
            if (hasCycle(entry.getKey(), adjMap, visitedMap, -1)) {
                return false;
            }
        }
        for (int key : adjMap.keySet()) {
            if (!visitedMapOuter.getOrDefault(key, false)) {
                return false;
            }
        }
        return true;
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
