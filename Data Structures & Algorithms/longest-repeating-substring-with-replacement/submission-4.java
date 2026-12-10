class Solution {
    public int characterReplacement(String s, int k) {
       if (s == null || s.isEmpty()) {
        return 0;
       } 

       /*
       maxchar
       result
       l, r
       c char r
       map freq char char+1
            if (maxchar != c) 
            map.get c
            if (maxchar <= c)
                machar = c
        maxl map.get maxchar
        if k <= r-l+1 
         result = max of result  r-l+1
       */
        char maxChar;
        int result = 0;
        int l = 0;
        int r = 0;
        Map<Character, Integer> freq = new HashMap<>();
        while(l < r && r < s.length()) {
            char c = s.charAt(r);
        }
       int max = 0;
       for (int i = 0; i < s.length(); i++ ) {
            int mis = 0;
            Character c = s.charAt(i);
            int right = i+1;
            while (mis <= k && right < s.length()) {
                Character newC = s.charAt(right);
                if (c != newC) {
                    mis++;
                } 
                if(mis<=k) {
                    max = Math.max(max, right-i+1);
                }
                right++;
            }
       }
       return max;
    }
}
