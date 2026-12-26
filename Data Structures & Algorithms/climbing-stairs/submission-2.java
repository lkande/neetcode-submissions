class Solution {

    public int climbStairs(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        if (n < 0) {
            return 0;
        }
        int[] mem = new int[n];
        mem[0] = 1;
        mem[1] = 1;
        for (int i = 2; i < n; i++) {
            mem[i] = mem[i-1] + mem[i-2];
        }
        return mem[n-1] + mem[n-2];
    }
/*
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
    }*/
}
