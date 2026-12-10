class Solution {
    public boolean checkInclusion(String s1, String s2) {
        /*
        set chars 
        itr s2
        if s2i is present in s1 and not in set chars
         add set
         if set size == s1.length()
            return true
        else 
            set.clear
           */
        if ((s1 == null || s2 == null) || (s1.length() == 0 || s1.length() == 0)) {
            return true;
        }
        Set<Character> freq = new HashSet<>();
        for (int i = 0; i< s2.length(); i++) {
            Character c = s2.charAt(i);
            if (s1.contains(c+"") && !freq.contains(c)) {
                freq.add(c);
                if (freq.size() == s1.length()) {
                    return true;
                }
            } else {
                freq.clear();
            }
        }
        return false;
    }
}
