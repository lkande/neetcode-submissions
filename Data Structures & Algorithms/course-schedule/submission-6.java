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
//            adjMap.get(edge[1]).add(edge[0]);
        }

        Map<Integer, Integer> visitedMap = new HashMap<>();
        for (int i = 0; i < numCourses; i++) {
            if (hasCycle(i, -1, adjMap, visitedMap)) {
                return false;
            }
        }
        return adjMap.size() == numCourses;
    }

    boolean hasCycle(int node, int parent, Map<Integer, List<Integer>> adjMap, Map<Integer, Integer> visitedMap) {
        if(visitedMap.getOrDefault(node, 0) == 2) {
            return false;
        }
        visitedMap.put(node, 1);
        List<Integer> neighbors = adjMap.get(node);
        for (int n : neighbors) {
            if (visitedMap.getOrDefault(n, 0) == 1) {
                return true;
            }
            if (hasCycle(n, node, adjMap, visitedMap)) {
                return true;
            }
        }
        visitedMap.put(node, 2);
        return false;
    }
}
