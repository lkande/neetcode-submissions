class Solution {
    public String minWindow(String s, String t) {
        /*
        find the freq in a map
        found
        itr over s...r< s.len || l<r
        c = s.charat
        if found in map
          freq--
         found ++
        else 

         if (found == t.len)
            minlen = min (minleng, r-l)
            l++
        else found < t.len
            r++

        */
        /*
        find freq in t
        match

        itr s
         itr l to s
         find freq in s
         if freq match
         match++
         if freq t < s
         continue
         if all match
         min = (min, r-l)
         
        return min;
        */

        if (s == null || t == null || s.isEmpty() || t.isEmpty()) {
            return null;
        }
        Map<Character, Integer> reqFreq = new HashMap<>();
        for (Character c : t.toCharArray()) {
            reqFreq.put(c, reqFreq.getOrDefault(c, 0) + 1);
        }
        int minLen = Integer.MAX_VALUE;
        String result = "";
        for (int i = 0; i < s.length(); i++) {
        int match = 0;
            Map<Character, Integer> subFreq = new HashMap<>();
            for (int j = i; j < s.length(); j++) {
                Character c = s.charAt(j);
                subFreq.put(c, subFreq.getOrDefault(c, 0) + 1);
                if (reqFreq.containsKey(c) && reqFreq.get(c) >= subFreq.get(c)) {
                    match++;
                }
                if (match == t.length() && minLen > (j-i+1) ) {
                    minLen = j-i+1;
                    result = s.substring(i,j+1);
                    break;
                }
            }
        }
        return result;

    }
}
