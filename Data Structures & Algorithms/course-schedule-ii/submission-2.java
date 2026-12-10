class Solution {

    int[] res = new int[0];
    int count = 0;
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        if (prerequisites == null || prerequisites.length == 0) {
            return IntStream.range(0, numCourses).toArray();
        }
        res = new int[numCourses];
        count = numCourses - 1;
        Map<Integer, List<Integer>> adjMap = new HashMap<>();
        Map<Integer, List<Integer>> adjMapC2Preq = new HashMap<>();

        // this will cover single disconnected node as well
        for (int i = 0; i < numCourses; i++) {
            adjMap.put(i, new ArrayList<>());
            adjMapC2Preq.put(i, new ArrayList<>());
        }
        for(int[] edge : prerequisites) {
            adjMap.get(edge[1]).add(edge[0]);
            adjMapC2Preq.get(edge[0]).add(edge[1]);
        }

        Map<Integer, Integer> visitedMap = new HashMap<>();
        for (int i = 0; i < numCourses; i++) {
            if (hasCycle(i, -1, adjMap, visitedMap)) {
                return new int[0];
            }
        }
        
/*        Queue<Integer> que = new LinkedList<>();
        for (Map.Entry<Integer, List<Integer>> entry : adjMapC2Preq.entrySet()) {
            if (entry.getValue().isEmpty()) {
                que.add(entry.getKey());
            }
        }

        List<Integer> res = new ArrayList<>();
        while(!que.isEmpty()) {
            int node = que.poll();
            if (adjMapC2Preq.get(node).isEmpty()) {
                res.add(node);
                for (int child : adjMap.get(node)) {
                    List<Integer> c2p = adjMapC2Preq.get(child);
                    c2p.remove(Integer.valueOf(node));
                    if (c2p.isEmpty()) {
                        que.add(child);
                    }
                }
            }
        }

        return res.stream().mapToInt(Integer::intValue).toArray();
*/      return res;

    }

    boolean hasCycle(int node, int parent, Map<Integer, List<Integer>> adjMap, Map<Integer, Integer> visitedMap) {
        if(visitedMap.getOrDefault(node, 0) == 2) {
            return false;
        }
        if(visitedMap.getOrDefault(node, 0) == 1) {
            return true;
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
        res[count--] = node;
        return false;
    }
}