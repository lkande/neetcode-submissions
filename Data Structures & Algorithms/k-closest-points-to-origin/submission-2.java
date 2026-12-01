public class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(b[0] * b[0] + b[1] * b[1],
                                      a[0] * a[0] + a[1] * a[1])
        );

        for (int i = 0; i < k && i < points.length; i++) {
            maxHeap.offer(points[i]);
        }
        for (int i = k;i < points.length; i++) {
            int[] point = points[i];
            int[] p2 = maxHeap.peek();
            if ((p2[0] * p2[0] + p2[1] * p2[1]) > (point[0] * point[0] + point[1] * point[1])) {
                maxHeap.offer(point);
                maxHeap.poll();
            }
        }

        int[][] res = new int[k][2];
        int i = 0;
        while (!maxHeap.isEmpty()) {
            res[i++] = maxHeap.poll();
        }
        return res;
    }
}