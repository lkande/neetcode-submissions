class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        Set<Character> substring = new LinkedHashSet<>();
        int max = 0;
        for (int i  = 0; i < s.length(); i++) {
            Character c = s.charAt(i);
            if (substring.contains(c)) {
                max = Math.max(max, substring.size());
                substring.remove(0);
            }
            substring.add(c);
        }
        max = Math.max(max, substring.size());
        return max;
    }
}
