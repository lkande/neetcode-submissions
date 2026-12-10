class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = Integer.MIN_VALUE;
        for (int pile : piles) {
            max = Math.max(max, pile);
        }
        int l = 1;
        int min = Integer.MAX_VALUE;
        while (l <= max) {
            int k = (l+max)/2;
            int total = 0;
            for (int pile : piles) {
                total += (int)Math.ceil((double)pile/k);
            }
            if (total <= h) {
                min = Math.min(min, k);
                //min = k;
                max = k-1;
            } else {
                l = k+1;
            }
        }
        return min;
    }
}
