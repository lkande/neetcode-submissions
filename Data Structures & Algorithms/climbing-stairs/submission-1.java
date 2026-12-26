class Solution {

    Map<Integer, Integer> mem = new HashMap<>();

    public int climbStairs(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        if (n < 0) {
            return 0;
        }

        if (!mem.containsKey(n-1)) mem.put(n-1, climbStairs(n - 1));
        if (!mem.containsKey(n-2)) mem.put(n-2, climbStairs(n - 2));

        return mem.get(n-1) + mem.get(n-2);
    }
}
