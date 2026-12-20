class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        if(edges == null || edges.length == 0 || edges[0].length==0) {
            return new int[0];
        }
        Dsu dsu = new Dsu(edges.length);
        int[] res = new int[0];
        for (int[] edge : edges) {
            if (!dsu.union(edge[0]-1, edge[1]-1)) {
                res = edge;
            }
        }
        return res;
    }

    class Dsu {
        int[] parent;
        int[] size;

        Dsu(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x) {
            if (x == parent[x]) {
                return x;
            }
            parent[x] = find(parent[x]);
            return parent[x];
        }

        boolean union(int x, int y) {
            int px = find(x);
            int py = find(y);
            if (px == py) {
                return false;
            }
            if (size[px] > size[py]) {
                parent[py] = px;
                size[px]+= size[py];
            } else {
                parent[px] = py;
                size[py]+= size[px];
            }
            return true;
        }
    }
}
