class Solution {
    public int longestConsecutive(int[] nums) {
          Set<Integer> set = new HashSet<>();
        for (int n : nums) {
            set.add(n);
        }

        int longest = 0;
        for (int n : set) {
            if (!set.contains(n - 1)) {          // n is the start of a sequence
                int cur = n;
                int length = 1;
                while (set.contains(cur + 1)) {  // walk up the sequence
                    cur++;
                    length++;
                }
                longest = Math.max(longest, length);
            }
        }
        return longest;
    }
}
