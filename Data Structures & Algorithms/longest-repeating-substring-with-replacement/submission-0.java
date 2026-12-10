class Solution {
    public int characterReplacement(String s, int k) {
       if (s == null || s.isEmpty() || k == 0) {
        return 0;
       } 
       int mis = 0;
       int max = 0;
       for (int i = 0; i < s.length(); i++ ) {
            Character c = s.charAt(i);
            int right = i+1;
            while (mis <= k && right < s.length()) {
                Character newC = s.charAt(right);
                if (c != newC) {
                    mis++;
                } else {
                    max = Math.max(max, right-i+1);
                }
                right++;
            }
       }
       return max;
    }
}
