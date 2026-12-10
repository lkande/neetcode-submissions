class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
    if (prerequisites == null || prerequisites.length == 0) {
            return true;
        }
        Map<Integer, List<Integer>> adjMap = new HashMap<>();

        // this will cover single disconnected node as well
        for (int i = 0; i < numCourses; i++) {
            adjMap.put(i, new ArrayList<>());
        }
        for(int[] edge : prerequisites) {
            adjMap.get(edge[0]).add(edge[1]);
            adjMap.get(edge[1]).add(edge[0]);
        }

        Map<Integer, Boolean> visitedMap = new HashMap<>();
        for (int i = 0; i < numCourses; i++) {
            if(visitedMap.getOrDefault(i, false)) {
                continue;
            }
            visitedMap.put(i, true);
            if (hasCycle(i, adjMap, visitedMap, -1)) {
                return false;
            }
        }
        return visitedMap.size() == numCourses;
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
    }}
