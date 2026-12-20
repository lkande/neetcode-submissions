class Solution {
    public int countComponents(int n, int[][] edges) {
        if (n == 0) {
            return 0;
        }
        if (edges == null || edges.length == 0) {
            return n;
        } 
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int[] e : edges) {
            map.computeIfAbsent(e[0], v -> new ArrayList<>()).add(e[1]);
            map.computeIfAbsent(e[1], v -> new ArrayList<>()).add(e[0]);
        }
        Set<Integer> vis = new HashSet<>();
        int res = 0;
        for (int i = 0; i < n; i++) {
            if (vis.contains(i)) {
                continue;
            }
            Queue<Integer> q = new ArrayDeque<>();
            q.offer(i);
            while (!q.isEmpty()) {
                int node = q.poll();
                vis.add(node);
                List<Integer> es = map.get(node);
                if (es != null && es.size() != 0) {
                    for (int e : es) {
                        if (!vis.contains(e)) {
                            q.offer(e);
                        }
                    }
                }
            }
            res++;
        }
        return res;
    }
}
