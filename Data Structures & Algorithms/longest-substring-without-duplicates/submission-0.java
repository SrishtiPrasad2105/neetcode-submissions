class Solution {
    public int lengthOfLongestSubstring(String s) {
        List<Character> seen = new ArrayList<>(); // chars in the current window
        int left = 0;
        int best = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            // shrink from the left until ch is no longer in the window
            while (seen.contains(ch)) {
                seen.remove(Character.valueOf(s.charAt(left)));
                left++;
            }

            seen.add(ch);
            best = Math.max(best, seen.size());
        }

        return best;
    }
}
